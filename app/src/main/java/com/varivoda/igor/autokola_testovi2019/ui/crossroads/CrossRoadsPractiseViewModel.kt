package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CrossroadsPracticeViewModel(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository,
    private val mode: CrossroadsPracticeMode,
    private val questionId: Int?
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CrossroadsPracticeUiState(mode = mode)
    )

    val uiState = _uiState.asStateFlow()

    private var loadingJob: Job? = null

    init {
        loadQuestions()
    }

    fun loadQuestions() {

        if (
            loadingJob?.isActive == true ||
            _uiState.value.isSaving
        ) return

        loadingJob = viewModelScope.launch {

            _uiState.value = CrossroadsPracticeUiState(
                mode = mode
            )

            try {

                val allQuestions =
                    mainRepository.getCrossroadQuestions()

                val statistics =
                    statisticsRepository.questionStatistics
                        .first()
                        .associateBy { it.questionId }

                val crossroads = allQuestions.map { question ->

                    val stats =
                        statistics[question.databaseId]

                    CrossroadQuestion(
                        id = question.databaseId,
                        testId = question.testId,
                        ordinalNumber = question.ordinalNumber,
                        questionText = question.questionText,
                        imageResource = question.imageResource,

                        choices = question.choices.split("#"),

                        correctAnswers = question.correctAnswer
                            .split(",")
                            .mapIndexedNotNull { index, value ->
                                index.takeIf {
                                    value.trim() == "1"
                                }
                            }
                            .toSet(),

                        correctCount =
                            stats?.correctCount ?: 0,

                        incorrectCount =
                            stats?.incorrectCount ?: 0,

                        consecutiveCorrectCount =
                            stats?.consecutiveCorrectCount ?: 0,

                        lastAnswerCorrect =
                            stats?.lastAnswerCorrect
                    )
                }

                val selectedQuestions = when (mode) {

                    CrossroadsPracticeMode.ALL ->
                        crossroads

                    CrossroadsPracticeMode.QUICK_QUIZ ->
                        crossroads.shuffled().take(10)

                    CrossroadsPracticeMode.MISTAKES ->
                        crossroads
                            .filter { it.isWrong }
                            .shuffled()

                    CrossroadsPracticeMode.SINGLE ->
                        crossroads.filter {
                            it.id == questionId
                        }
                }

                _uiState.value = CrossroadsPracticeUiState(
                    mode = mode,
                    isLoading = false,
                    questions = selectedQuestions
                )

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage =
                            "Nije moguće učitati raskrižja."
                    )
                }
            }
        }
    }

    fun onAnswerSelected(index: Int) {

        _uiState.update { state ->

            val question = state.currentQuestion

            if (
                state.isLoading ||
                state.isSaving ||
                state.isFinished ||
                state.isAnswerConfirmed ||
                question == null ||
                index !in question.choices.indices ||
                question.choices[index].isBlank()
            ) {

                state

            } else {

                val selected = if (
                    index in state.selectedAnswers
                ) {
                    state.selectedAnswers - index
                } else {
                    state.selectedAnswers + index
                }

                state.copy(
                    selectedAnswers = selected
                )
            }
        }
    }

    fun confirmAnswer() {

        val state = _uiState.value

        if (!state.canConfirm) return

        val question = state.currentQuestion ?: return

        val isCorrect =
            state.selectedAnswers == question.correctAnswers

        _uiState.update {
            it.copy(
                isSaving = true,
                errorMessage = null
            )
        }

        viewModelScope.launch {

            try {

                statisticsRepository.recordAnswer(
                    questionId = question.id,
                    isCorrect = isCorrect
                )

                _uiState.update {

                    it.copy(
                        isSaving = false,
                        isAnswerConfirmed = true,
                        isAnswerCorrect = isCorrect,

                        correctCount = it.correctCount +
                                if (isCorrect) 1 else 0,

                        incorrectCount = it.incorrectCount +
                                if (isCorrect) 0 else 1,

                        wrongQuestionIds = if (isCorrect) {
                            it.wrongQuestionIds
                        } else {
                            it.wrongQuestionIds + question.id
                        }
                    )
                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage =
                            "Nije moguće spremiti odgovor."
                    )
                }
            }
        }
    }

    fun nextQuestion() {

        _uiState.update { state ->

            if (
                !state.isAnswerConfirmed ||
                state.isSaving ||
                state.isFinished
            ) {

                state

            } else if (state.isLastQuestion) {

                state.copy(
                    isFinished = true
                )

            } else {

                state.copy(
                    currentIndex = state.currentIndex + 1,
                    selectedAnswers = emptySet(),
                    isAnswerConfirmed = false,
                    isAnswerCorrect = false,
                    errorMessage = null
                )
            }
        }
    }

    fun repeatMistakes() {

        val state = _uiState.value

        if (!state.isFinished || state.isSaving) return

        val wrongQuestions = state.questions.filter {
            it.id in state.wrongQuestionIds
        }

        if (wrongQuestions.isEmpty()) return

        _uiState.value = CrossroadsPracticeUiState(
            mode = CrossroadsPracticeMode.MISTAKES,
            isLoading = false,
            questions = wrongQuestions.shuffled()
        )
    }

    fun restartPractice() {

        val state = _uiState.value

        if (
            !state.isFinished ||
            state.isSaving ||
            state.questions.isEmpty()
        ) return

        _uiState.value = CrossroadsPracticeUiState(
            mode = state.mode,
            isLoading = false,
            questions = state.questions
        )
    }
}