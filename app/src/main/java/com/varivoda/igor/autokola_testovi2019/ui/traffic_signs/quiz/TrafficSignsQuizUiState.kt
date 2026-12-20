package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSign

data class TrafficSignQuizQuestion(
    val sign: TrafficSign,
    val answers: List<String>,
    val correctAnswerIndex: Int
)

data class TrafficSignsQuizUiState(
    val isLoading: Boolean = true,
    val questions: List<TrafficSignQuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val isFinished: Boolean = false,
    val errorMessage: String? = null
) {

    val currentQuestion: TrafficSignQuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val totalQuestions: Int
        get() = questions.size

    val answeredQuestions: Int
        get() = correctCount + incorrectCount

    val isAnswerConfirmed: Boolean
        get() = selectedAnswerIndex != null

    val isLastQuestion: Boolean
        get() = currentIndex == questions.lastIndex

    val progress: Float
        get() = if (totalQuestions > 0) {
            answeredQuestions.toFloat() / totalQuestions
        } else {
            0f
        }

    val percentage: Int
        get() = (progress * 100).toInt()

    val successPercentage: Int
        get() = if (totalQuestions > 0) {
            correctCount * 100 / totalQuestions
        } else {
            0
        }
}