package com.varivoda.igor.autokola_testovi2019.ui.firstaid.quiz


import com.varivoda.igor.autokola_testovi2019.ui.firstaid.FirstAidQuizQuestion
import kotlin.math.roundToInt

data class FirstAidQuizUiState(
    val isLoading: Boolean = true,
    val questions: List<FirstAidQuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswer: Int? = null,
    val isAnswerConfirmed: Boolean = false,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val isFinished: Boolean = false,
    val errorMessage: String? = null
) {

    val currentQuestion: FirstAidQuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val totalQuestions: Int
        get() = questions.size

    val currentQuestionNumber: Int
        get() = currentIndex + 1

    val answeredQuestions: Int
        get() = correctCount + incorrectCount

    val isLastQuestion: Boolean
        get() = questions.isNotEmpty() &&
                currentIndex == questions.lastIndex

    val isAnswerCorrect: Boolean
        get() = isAnswerConfirmed &&
                selectedAnswer == currentQuestion?.correctAnswer

    val canConfirm: Boolean
        get() = !isLoading &&
                !isFinished &&
                !isAnswerConfirmed &&
                currentQuestion != null &&
                selectedAnswer != null

    val progress: Float
        get() = if (totalQuestions > 0) {
            answeredQuestions.toFloat() / totalQuestions
        } else {
            0f
        }

    val percentage: Int
        get() = if (totalQuestions > 0) {
            (correctCount.toFloat() / totalQuestions * 100)
                .roundToInt()
        } else {
            0
        }
}