package com.varivoda.igor.autokola_testovi2019.ui.daily

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences
import com.varivoda.igor.autokola_testovi2019.data.repo.MainRepositoryInterface
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

class DailyQuestionViewModel(
    private val mainRepository: MainRepositoryInterface,
    private val statisticsRepository: StatisticsRepository,
    private val preferences: Preferences
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(DailyQuestionUiState())

    val uiState = _uiState.asStateFlow()

    private var loadingJob: Job? = null

    fun loadDailyQuestion() {

        if (loadingJob?.isActive == true) return
        if (_uiState.value.isSaving) return

        loadingJob = viewModelScope.launch {

            val today = LocalDate.now()

            _uiState.value = DailyQuestionUiState(
                date = today.toString()
            )

            try {

                val totalQuestions =
                    mainRepository.getQuestionsCount()

                if (totalQuestions <= 0) {

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Pitanje nije dostupno."
                        )
                    }

                    return@launch
                }

                val offset = Math.floorMod(
                    today.toEpochDay(),
                    totalQuestions.toLong()
                ).toInt()

                val question =
                    mainRepository.getDailyQuestion(offset)

                if (question == null) {

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Pitanje nije dostupno."
                        )
                    }

                    return@launch
                }

                val isAnswered =
                    preferences.getDailyQuestionAnsweredDate() ==
                            today.toString()

                val correctAnswers = question.correctAnswer
                    .split(",")
                    .mapIndexedNotNull { index, value ->
                        index.takeIf { value.trim() == "1" }
                    }
                    .toSet()

                val selectedAnswers = if (isAnswered) {

                    preferences.getDailyQuestionSelectedAnswers()
                        .mapNotNull { it.toIntOrNull() }
                        .toSet()

                } else {

                    emptySet()
                }

                _uiState.value = DailyQuestionUiState(
                    isLoading = false,
                    date = today.toString(),
                    questionId = question.databaseId,
                    questionText = question.questionText,
                    imageResource = question.imageResource,
                    choices = question.choices.split("#"),
                    selectedAnswers = selectedAnswers,
                    correctAnswers = correctAnswers,
                    isAnswered = isAnswered,
                    isCorrect = isAnswered &&
                            selectedAnswers == correctAnswers
                )

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage =
                            "Nije moguće učitati pitanje dana."
                    )
                }
            }
        }
    }

    fun onAnswerSelected(index: Int) {

        _uiState.update { state ->

            if (
                state.isAnswered ||
                state.isSaving ||
                state.isLoading ||
                index !in state.choices.indices
            ) {

                state

            } else {

                state.copy(
                    selectedAnswers =
                        if (index in state.selectedAnswers) {
                            state.selectedAnswers - index
                        } else {
                            state.selectedAnswers + index
                        }
                )
            }
        }
    }

    fun confirmAnswer() {

        val state = _uiState.value

        if (!state.canConfirm) return

        if (state.date != LocalDate.now().toString()) {
            loadDailyQuestion()
            return
        }

        if (
            preferences.getDailyQuestionAnsweredDate() ==
            state.date
        ) {
            loadDailyQuestion()
            return
        }

        _uiState.update {
            it.copy(
                isSaving = true,
                errorMessage = null
            )
        }

        viewModelScope.launch {

            try {

                val isCorrect =
                    state.selectedAnswers == state.correctAnswers

                // Spremanje u postojeću statistiku
                statisticsRepository.recordAnswer(
                    questionId = state.questionId,
                    isCorrect = isCorrect
                )

                // Označavanje dnevnog pitanja kao riješenog
                preferences.saveDailyQuestionAnswer(
                    date = state.date,
                    answers = state.selectedAnswers
                        .map { it.toString() }
                        .toSet()
                )

                _uiState.update {
                    it.copy(
                        isSaving = false,
                        isAnswered = true,
                        isCorrect = isCorrect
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
}