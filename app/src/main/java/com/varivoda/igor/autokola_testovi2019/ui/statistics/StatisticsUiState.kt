package com.varivoda.igor.autokola_testovi2019.ui.statistics


data class StatisticsUiState(
    val isLoading: Boolean = true,

    val totalQuestions: Int = 494,
    val masteredQuestions: Int = 0,
    val learningQuestions: Int = 0,
    val wrongQuestions: Int = 0,
    val unansweredQuestions: Int = 494,

    val completedTests: Int = 0,
    val passedTests: Int = 0,
    val accuracy: Int = 0,
    val learningTime: String = "0 min",

    val activity7Days: List<Int> = List(7) { 0 },
    val activity30Days: List<Int> = List(7) { 0 },

    val activity7Labels: List<String> = emptyList(),
    val activity30Labels: List<String> = emptyList(),

    val testResults: List<Int?> = List(13) { null },

    val recentAttempts: List<TestAttempt> = emptyList()
)

data class TestAttempt(
    val testId: Int,
    val percentage: Int,
    val date: String,
    val passed: Boolean
)