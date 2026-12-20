package com.varivoda.igor.autokola_testovi2019.ui.test

import android.os.CountDownTimer
import android.os.SystemClock
import android.text.format.DateUtils
import androidx.lifecycle.*
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAnswer
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAttempt
import com.varivoda.igor.autokola_testovi2019.data.entity.TestResultEntity
import com.varivoda.igor.autokola_testovi2019.data.model.CheckboxState
import com.varivoda.igor.autokola_testovi2019.data.model.ChoiceDTO
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.model.studyDay
import com.varivoda.igor.autokola_testovi2019.data.repo.LearningRecorder
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import kotlinx.coroutines.launch
import java.util.UUID

class TestViewModel(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository
) : ViewModel() {

    companion object {

        private const val DONE = 0L

        private const val ONE_SECOND = 1000L

        private const val COUNTDOWN_TIME = 60000L

    }


    private lateinit var timer: CountDownTimer
    private var questionsLoaded = false
    private var questionsLoading = false


    val currentTime: LiveData<Long>
        get() = _currentTime
    val currentQuestion: LiveData<Pair<QuestionEntity, ChoiceDTO>>
        get() = _currentQuestion
    val isLastQuestion: LiveData<Boolean>
        get() = _isLastQuestion
    val imageResource: LiveData<Int>
        get() = _imageResource
    val questionResult: LiveData<Pair<String, Int>>
        get() = _questionResult
    val checkBoxState: LiveData<CheckboxState>
        get() = _checkBoxState
    val closeTest: LiveData<Boolean>
        get() = _closeTest
    val rightAnswerShowing: LiveData<Boolean>
        get() = _rightAnswerShowing
    val showFinishState: LiveData<Boolean>
        get() = _showFinishState

    private val _showFinishState = MutableLiveData<Boolean>()
    private val _rightAnswerShowing: MutableLiveData<Boolean> = MutableLiveData(true)
    private val _closeTest = MutableLiveData<Boolean>()
    private val _checkBoxState = MutableLiveData(CheckboxState())
    private val _questionResult = MutableLiveData<Pair<String, Int>>()
    private var _isLastQuestion = MutableLiveData<Boolean>()
    private val _currentQuestion = MutableLiveData<Pair<QuestionEntity, ChoiceDTO>>()
    private val _currentTime = MutableLiveData<Long>()
    private val _imageResource = MutableLiveData<Int>()
    val currentTimeString = currentTime.map { time ->
        DateUtils.formatElapsedTime(time)
    }
    var currentQuestionId = 0
    var questionList = listOf<QuestionEntity>()

    var totalPositiveAnswers = 0
    var crossroadFailed = false



    val passed: Boolean
        get() = totalPositiveAnswers > 33 && !crossroadFailed

    private var activeSince: Long? = null
    private var activeMillis = 0L
    private var timedOut = false
    private var examStarted = false
    private var examFinished = false

    private val recordedQuestionIds = mutableSetOf<Int>()

    fun resumeLearning() {
        if (
            examStarted &&
            !examFinished &&
            !timedOut &&
            activeSince == null
        ) {
            activeSince = SystemClock.elapsedRealtime()
        }
    }

    fun pauseLearning() {
        val started = activeSince ?: return

        activeMillis += SystemClock.elapsedRealtime() - started
        activeSince = null
    }

    fun onConfirmClicked() {

        if (
            !::timer.isInitialized ||
            timedOut ||
            examFinished ||
            _showFinishState.value == true
        ) return

        val question = _currentQuestion.value?.first ?: return

        if (_rightAnswerShowing.value == false) {

            val state = _checkBoxState.value ?: return

            val selected = listOf(
                state.firstChecked,
                state.secondChecked,
                state.thirdChecked
            )

            val correctIndexes = question.correctAnswer
                .split(",")
                .map { it == "1" }

            val correct = selected == correctIndexes

            if (correct) {
                totalPositiveAnswers++
            } else if (currentQuestionId in 20..23) {
                crossroadFailed = true
            }

            // SPREMANJE STATISTIKE PITANJA

            if (recordedQuestionIds.add(question.databaseId)) {

                ServiceLocator.applicationScope.launch {
                    statisticsRepository.recordAnswer(
                        questionId = question.databaseId,
                        isCorrect = correct
                    )
                }
            }

            _rightAnswerShowing.value = true

            val answers = correctIndexes
                .mapIndexedNotNull { index, value ->
                    (index + 1).takeIf { value }
                }
                .joinToString(",")

            _questionResult.value = Pair(
                if (correct) "" else "Točan odgovor je pod $answers",
                totalPositiveAnswers
            )

            if (currentQuestionId == questionList.size) {
                _isLastQuestion.value = true
            }

        } else if (currentQuestionId == questionList.size) {

            timer.cancel()

            finishLearning(passed)

            _showFinishState.value = true

        } else {

            _checkBoxState.value = CheckboxState()

            currentQuestionId++

            showCurrentQuestion()
        }
    }

    private fun finishLearning(passed: Boolean) {

        if (!examStarted || examFinished) return

        examFinished = true

        pauseLearning()

        val testId = questionList.firstOrNull()?.testId ?: return

        val result = TestResultEntity(
            testId = testId,

            correctAnswers = totalPositiveAnswers,

            incorrectAnswers = (
                    recordedQuestionIds.size - totalPositiveAnswers
                    ).coerceAtLeast(0),

            earnedPoints = totalPositiveAnswers,

            totalPoints = questionList.size,

            isPassed = passed,

            durationInSeconds = activeMillis / 1000L,

            completedAt = System.currentTimeMillis()
        )

        ServiceLocator.applicationScope.launch {
            statisticsRepository.saveTestResult(result)
        }
    }

    override fun onCleared() {

        pauseLearning()

        if (::timer.isInitialized) {
            timer.cancel()
        }

        super.onCleared()
    }

    fun getQuestionListForTestId(testId: Int) {
        if (questionsLoaded || questionsLoading) return
        questionsLoading = true
        viewModelScope.launch {
            try {
                questionList = mainRepository.getQuestionListForTestId(testId)
                currentQuestionId = 1
                showCurrentQuestion()
                questionsLoaded = true
            } finally {
                questionsLoading = false
            }
        }
    }

    private fun showCurrentQuestion() {
        val item = questionList.find { it.ordinalNumber == currentQuestionId } ?: return
        val listOfChoices = item.choices.split("#")
        val choiceDTO = ChoiceDTO(
            listOfChoices[0],
            listOfChoices[1],
            if (listOfChoices.size == 3) listOfChoices[2] else ""
        )
        _rightAnswerShowing.value = false
        _currentQuestion.value = Pair(item, choiceDTO)
    }

    fun setImageResource(resource: Int){
        _imageResource.value = resource
    }

    fun closeTest(){
        _closeTest.value = true
    }
    fun clearCloseTest(){
        _closeTest.value = null
    }
    fun clearShowFinishState(){
        _showFinishState.value = null
    }

    fun startExam() {

        if (
            ::timer.isInitialized ||
            questionList.isEmpty()
        ) return

        examStarted = true
        examFinished = false
        timedOut = false

        activeMillis = 0L
        activeSince = null

        recordedQuestionIds.clear()

        resumeLearning()

        timer = object : CountDownTimer(
            COUNTDOWN_TIME * 45,
            ONE_SECOND
        ) {

            override fun onTick(millisUntilFinished: Long) {

                _currentTime.value =
                    millisUntilFinished / ONE_SECOND
            }

            override fun onFinish() {

                timedOut = true

                finishLearning(passed = false)

                _currentTime.value = DONE
            }
        }

        _currentTime.value = COUNTDOWN_TIME * 45 / ONE_SECOND

        timer.start()
    }


    val answeredQuestionsCount: Int
        get() = recordedQuestionIds.size

    val incorrectAnswersCount: Int
        get() = (answeredQuestionsCount - totalPositiveAnswers)
            .coerceAtLeast(0)

    fun onAnswerSelected(index: Int, checked: Boolean) {

        if (
            !examStarted ||
            examFinished ||
            timedOut ||
            _rightAnswerShowing.value == true
        ) return

        val previousState = _checkBoxState.value ?: return

        val newState = CheckboxState().apply {

            firstChecked = previousState.firstChecked
            secondChecked = previousState.secondChecked
            thirdChecked = previousState.thirdChecked

            when (index) {
                0 -> firstChecked = checked
                1 -> secondChecked = checked
                2 -> thirdChecked = checked
            }
        }

        _checkBoxState.value = newState
    }


}