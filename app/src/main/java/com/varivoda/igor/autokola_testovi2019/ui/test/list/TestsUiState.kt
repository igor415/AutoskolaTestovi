package com.varivoda.igor.autokola_testovi2019.ui.test.list

data class TestListItem(
    val testId: Int,
    val questionCount: Int = 38,
    val attempts: Int = 0,
    val bestPercentage: Int = 0,
    val isPassed: Boolean = false
)

data class TestsUiState(
    val isLoading: Boolean = true,
    val tests: List<TestListItem> = emptyList(),
    val errorMessage: String? = null
) {

    val totalTests: Int
        get() = tests.size

    val totalQuestions: Int
        get() = tests.sumOf { it.questionCount }

    val passedTests: Int
        get() = tests.count { it.isPassed }
}