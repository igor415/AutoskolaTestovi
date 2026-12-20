package com.varivoda.igor.autokola_testovi2019.ui.mistake


data class MistakesUiState(
    val isLoading: Boolean = true,
    val correctedQuestions: Int = 0,
    val questions: List<MistakeQuestion> = emptyList()
)

data class MistakeQuestion(
    val questionId: Int,
    val testId: Int,
    val ordinalNumber: Int,
    val questionText: String,
    val imageResource: String,
    val correctAnswers: List<String>,
    val incorrectCount: Int,
    val lastAnsweredAt: Long
)

enum class MistakesFilter(val title: String) {
    ALL("Sva pitanja"),
    FREQUENT("Najčešće pogreške"),
    RECENT("Nedavne")
}