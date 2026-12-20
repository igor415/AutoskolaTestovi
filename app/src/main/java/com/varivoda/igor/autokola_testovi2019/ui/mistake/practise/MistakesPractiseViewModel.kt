package com.varivoda.igor.autokola_testovi2019.ui.mistake.practise

import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Dodaj import za StatisticsRepository

class MistakesPracticeViewModel(
    private val repository: StatisticsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        MistakesPracticeUiState()
    )

    val uiState = _uiState.asStateFlow()

    init {
        loadQuestions()
    }

    fun loadQuestions() {

        if (_uiState.value.isSaving) return

        _uiState.value = MistakesPracticeUiState()

        viewModelScope.launch {

            try {

                val questions = repository.mistakeQuestions
                    .first()
                    .map { question ->

                        PracticeQuestion(
                            questionId = question.questionId,
                            testId = question.testId,
                            ordinalNumber = question.ordinalNumber,
                            questionText = question.questionText,
                            imageResource = question.imageResource,
                            choices = question.choices.split("#"),
                            correctIndexes = question.correctAnswer
                                .split(",")
                                .mapIndexedNotNull { index, value ->
                                    index.takeIf {
                                        value.trim() == "1"
                                    }
                                }
                                .toSet(),
                            incorrectCount = question.incorrectCount
                        )
                    }
                    .shuffled()

                _uiState.value = MistakesPracticeUiState(
                    isLoading = false,
                    questions = questions
                )

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Nije moguće učitati pitanja."
                    )
                }
            }
        }
    }

    fun onAnswerSelected(index: Int) {

        _uiState.update { state ->

            if (
                state.isAnswerConfirmed ||
                state.isSaving ||
                state.isFinished
            ) {
                return@update state
            }

            val question = state.currentQuestion
                ?: return@update state

            if (
                index !in question.choices.indices ||
                question.choices[index].isBlank()
            ) {
                return@update state
            }

            val selected = state.selectedAnswers.toMutableSet()

            if (index in selected) {
                selected.remove(index)
            } else {
                selected.add(index)
            }

            state.copy(
                selectedAnswers = selected
            )
        }
    }

    fun confirmAnswer() {

        val state = _uiState.value

        if (
            state.isAnswerConfirmed ||
            state.isSaving ||
            state.isFinished ||
            state.selectedAnswers.isEmpty()
        ) return

        val question = state.currentQuestion ?: return

        val isCorrect =
            state.selectedAnswers == question.correctIndexes

        _uiState.update {
            it.copy(
                isSaving = true,
                errorMessage = null
            )
        }

        viewModelScope.launch {

            try {

                repository.recordAnswer(
                    questionId = question.questionId,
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
                                if (isCorrect) 0 else 1
                    )
                }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage =
                            "Odgovor nije spremljen. Pokušaj ponovno."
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
                return@update state
            }

            if (state.isLastQuestion) {

                state.copy(
                    isFinished = true
                )

            } else {

                state.copy(
                    currentIndex = state.currentIndex + 1,
                    selectedAnswers = emptySet(),
                    isAnswerConfirmed = false,
                    isAnswerCorrect = null,
                    errorMessage = null
                )
            }
        }
    }
}