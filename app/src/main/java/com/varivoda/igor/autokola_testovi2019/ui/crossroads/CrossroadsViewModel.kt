package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CrossroadsViewModel(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository
) : ViewModel() {

    private val questions =
        MutableStateFlow<List<QuestionEntity>?>(null)

    private val loadingError =
        MutableStateFlow<String?>(null)

    private var loadingJob: Job? = null

    val uiState: StateFlow<CrossroadsUiState> = combine(
        questions,
        statisticsRepository.questionStatistics,
        loadingError
    ) { questionList, statistics, error ->

        val statisticsMap = statistics.associateBy {
            it.questionId
        }

        val crossroads = questionList.orEmpty().map { question ->

            val stats = statisticsMap[question.databaseId]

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
                        index.takeIf { value.trim() == "1" }
                    }
                    .toSet(),

                correctCount = stats?.correctCount ?: 0,
                incorrectCount = stats?.incorrectCount ?: 0,

                consecutiveCorrectCount =
                    stats?.consecutiveCorrectCount ?: 0,

                lastAnswerCorrect =
                    stats?.lastAnswerCorrect
            )
        }

        CrossroadsUiState(
            isLoading = questionList == null && error == null,
            questions = crossroads,
            errorMessage = error
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CrossroadsUiState()
    )

    init {
        loadQuestions()
    }

    fun loadQuestions() {

        if (loadingJob?.isActive == true) return

        loadingJob = viewModelScope.launch {

            loadingError.value = null

            try {

                questions.value =
                    mainRepository.getCrossroadQuestions()

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                loadingError.value =
                    "Nije moguće učitati raskrižja."
            }
        }
    }
}