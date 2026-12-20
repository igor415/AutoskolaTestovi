package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import kotlin.math.roundToInt

data class CrossroadsUiState(
    val isLoading: Boolean = true,
    val questions: List<CrossroadQuestion> = emptyList(),
    val errorMessage: String? = null
) {

    val totalQuestions: Int
        get() = questions.size

    val masteredQuestions: Int
        get() = questions.count { it.isMastered }

    val wrongQuestions: Int
        get() = questions.count { it.isWrong }

    val unansweredQuestions: Int
        get() = questions.count { !it.isAnswered }

    val progress: Float
        get() = if (totalQuestions > 0) {
            masteredQuestions.toFloat() / totalQuestions
        } else {
            0f
        }

    val percentage: Int
        get() = (progress * 100).roundToInt()
}

data class CrossroadQuestion(
    val id: Int,
    val testId: Int,
    val ordinalNumber: Int,
    val questionText: String,
    val imageResource: String,
    val choices: List<String>,
    val correctAnswers: Set<Int>,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val consecutiveCorrectCount: Int = 0,
    val lastAnswerCorrect: Boolean? = null
) {

    val isMastered: Boolean
        get() = consecutiveCorrectCount >= 1

    val isWrong: Boolean
        get() = lastAnswerCorrect == false

    val isAnswered: Boolean
        get() = correctCount + incorrectCount > 0
}