package com.varivoda.igor.autokola_testovi2019.ui.test

import kotlin.math.roundToInt

data class TestUiState(
    val testId: Int = 1,
    val totalQuestions: Int = 38,
    val currentQuestionNumber: Int = 1,
    val questionText: String = "",
    val imageResource: String = "",
    val choices: List<String> = emptyList(),
    val selectedAnswers: Set<Int> = emptySet(),
    val correctAnswers: Set<Int> = emptySet(),
    val remainingTime: String = "45:00",
    val remainingSeconds: Long = 2700L,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val isLoading: Boolean = true,
    val isStarted: Boolean = false,
    val isAnswerConfirmed: Boolean = false,
    val isLastQuestion: Boolean = false,
    val isFinished: Boolean = false,
    val isPassed: Boolean = false,
    val crossroadFailed: Boolean = false,
    val feedbackMessage: String? = null
) {

    val answeredQuestions: Int
        get() = correctCount + incorrectCount

    val progress: Float
        get() = if (totalQuestions > 0) {
            (answeredQuestions.toFloat() / totalQuestions)
                .coerceIn(0f, 1f)
        } else {
            0f
        }

    val percentage: Int
        get() = if (totalQuestions > 0) {
            (correctCount * 100f / totalQuestions).roundToInt()
        } else {
            0
        }

    val isCurrentAnswerCorrect: Boolean
        get() = isAnswerConfirmed &&
                selectedAnswers == correctAnswers
}