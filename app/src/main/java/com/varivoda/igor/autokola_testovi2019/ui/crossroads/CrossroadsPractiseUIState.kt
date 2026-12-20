package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import kotlin.math.roundToInt

data class CrossroadsPracticeUiState(
    val mode: CrossroadsPracticeMode =
        CrossroadsPracticeMode.ALL,

    val isLoading: Boolean = true,
    val isSaving: Boolean = false,

    val questions: List<CrossroadQuestion> = emptyList(),
    val currentIndex: Int = 0,

    val selectedAnswers: Set<Int> = emptySet(),

    val isAnswerConfirmed: Boolean = false,
    val isAnswerCorrect: Boolean = false,

    val correctCount: Int = 0,
    val incorrectCount: Int = 0,

    val wrongQuestionIds: Set<Int> = emptySet(),

    val isFinished: Boolean = false,
    val errorMessage: String? = null
) {

    val currentQuestion: CrossroadQuestion?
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

    val progress: Float
        get() = if (totalQuestions > 0) {
            answeredQuestions.toFloat() / totalQuestions
        } else {
            0f
        }

    val percentage: Int
        get() = if (totalQuestions > 0) {
            (correctCount.toFloat() /
                    totalQuestions * 100).roundToInt()
        } else {
            0
        }

    val canConfirm: Boolean
        get() = !isLoading &&
                !isSaving &&
                !isFinished &&
                !isAnswerConfirmed &&
                currentQuestion != null &&
                selectedAnswers.isNotEmpty()
}