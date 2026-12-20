package com.varivoda.igor.autokola_testovi2019.ui.mistake.practise


data class PracticeQuestion(
    val questionId: Int,
    val testId: Int,
    val ordinalNumber: Int,
    val questionText: String,
    val imageResource: String,
    val choices: List<String>,
    val correctIndexes: Set<Int>,
    val incorrectCount: Int
)

data class MistakesPracticeUiState(
    val isLoading: Boolean = true,
    val questions: List<PracticeQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Set<Int> = emptySet(),
    val isAnswerConfirmed: Boolean = false,
    val isAnswerCorrect: Boolean? = null,
    val isSaving: Boolean = false,
    val correctCount: Int = 0,
    val incorrectCount: Int = 0,
    val isFinished: Boolean = false,
    val errorMessage: String? = null
) {

    val currentQuestion: PracticeQuestion?
        get() = questions.getOrNull(currentIndex)

    val totalQuestions: Int
        get() = questions.size

    val answeredQuestions: Int
        get() = correctCount + incorrectCount

    val progress: Float
        get() = if (totalQuestions > 0) {
            answeredQuestions.toFloat() / totalQuestions
        } else {
            0f
        }

    val isLastQuestion: Boolean
        get() = currentIndex == questions.lastIndex
}