package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import androidx.lifecycle.ViewModel
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSign
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TrafficSignsQuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        TrafficSignsQuizUiState()
    )

    val uiState = _uiState.asStateFlow()

    private var catalog: List<TrafficSign> = emptyList()

    fun startQuiz(signs: List<TrafficSign>) {

        catalog = signs

        val availableSigns = signs
            .filter {
                it.title.isNotBlank() &&
                        it.imageResource.isNotBlank()
            }
            .distinctBy {
                it.title.trim().lowercase()
            }

        if (availableSigns.size < 4) {

            _uiState.value = TrafficSignsQuizUiState(
                isLoading = false,
                errorMessage = "Nema dovoljno znakova za pokretanje kviza."
            )

            return
        }

        val selectedSigns = availableSigns
            .shuffled()
            .take(10)

        val questions = selectedSigns.map { sign ->

            val incorrectAnswers = availableSigns
                .filter { it.code != sign.code }
                .shuffled()
                .take(3)
                .map { it.title }

            val answers = (
                    incorrectAnswers + sign.title
                    ).shuffled()

            TrafficSignQuizQuestion(
                sign = sign,
                answers = answers,
                correctAnswerIndex = answers.indexOf(sign.title)
            )
        }

        _uiState.value = TrafficSignsQuizUiState(
            isLoading = false,
            questions = questions
        )
    }

    fun selectAnswer(index: Int) {

        _uiState.update { state ->

            val question = state.currentQuestion
                ?: return@update state

            if (
                state.isAnswerConfirmed ||
                state.isFinished ||
                index !in question.answers.indices
            ) {
                return@update state
            }

            val isCorrect =
                index == question.correctAnswerIndex

            state.copy(
                selectedAnswerIndex = index,

                correctCount = state.correctCount +
                        if (isCorrect) 1 else 0,

                incorrectCount = state.incorrectCount +
                        if (isCorrect) 0 else 1
            )
        }
    }

    fun nextQuestion() {

        _uiState.update { state ->

            if (
                !state.isAnswerConfirmed ||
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
                    selectedAnswerIndex = null
                )
            }
        }
    }

    fun restartQuiz() {
        startQuiz(catalog)
    }
}