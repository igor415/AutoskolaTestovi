package com.varivoda.igor.autokola_testovi2019.ui.statistics


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.varivoda.igor.autokola_testovi2019.data.repo.StatisticsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

// Dodaj import za svoj StatisticsRepository

class StatisticsViewModel(
    private val repository: StatisticsRepository
) : ViewModel() {

    private val totalQuestions = 494
    private val totalTests = 13

    private val locale = Locale.forLanguageTag("hr-HR")

    val uiState = combine(
        repository.questionStatistics,
        repository.testResults,
        repository.observeActivity(30)
    ) { questions, results, activity ->

        // -----------------------------------
        // STATISTIKA PITANJA
        // -----------------------------------

        val masteredQuestions = questions.count {
            it.consecutiveCorrectCount >= 1
        }

        val learningQuestions = 0

        val wrongQuestions = questions.count {
            it.lastAnswerCorrect == false
        }

        val unansweredQuestions = (
                totalQuestions -
                        masteredQuestions -
                        learningQuestions -
                        wrongQuestions
                ).coerceAtLeast(0)

        val correctAnswers = questions.sumOf {
            it.correctCount.toLong()
        }

        val incorrectAnswers = questions.sumOf {
            it.incorrectCount.toLong()
        }

        val totalAnswers = correctAnswers + incorrectAnswers

        val accuracy = if (totalAnswers > 0) {
            (
                    correctAnswers.toDouble() /
                            totalAnswers * 100
                    ).roundToInt()
        } else {
            0
        }

        // -----------------------------------
        // STATISTIKA TESTOVA
        // -----------------------------------

        val completedTests = results.size

        val passedTests = results.count {
            it.isPassed
        }

        val learningTime = formatLearningTime(
            results.sumOf { it.durationInSeconds }
        )

        val testResults = (1..totalTests).map { testId ->

            results
                .filter { it.testId == testId }
                .mapNotNull { result ->
                    if (result.totalPoints > 0) {
                        calculatePercentage(
                            result.earnedPoints,
                            result.totalPoints
                        )
                    } else {
                        null
                    }
                }
                .maxOrNull()
        }

        // -----------------------------------
        // POSLJEDNJI POKUŠAJI
        // -----------------------------------

        val recentAttempts = results
            .sortedByDescending { it.completedAt }
            .take(3)
            .map { result ->

                TestAttempt(
                    testId = result.testId,

                    percentage = calculatePercentage(
                        result.earnedPoints,
                        result.totalPoints
                    ),

                    date = formatAttemptDate(
                        result.completedAt
                    ),

                    passed = result.isPassed
                )
            }

        // -----------------------------------
        // AKTIVNOST UČENJA
        // -----------------------------------

        val today = LocalDate.now()

        val activityMap = activity.associate {
            it.date to it.answeredQuestions
        }

        val last7Days = (6 downTo 0).map {
            today.minusDays(it.toLong())
        }

        val activity7Days = last7Days.map { date ->
            activityMap[date.toString()] ?: 0
        }

        val dayFormatter = DateTimeFormatter.ofPattern(
            "EEE",
            locale
        )

        val activity7Labels = last7Days.map {
            it.format(dayFormatter)
                .removeSuffix(".")
                .replaceFirstChar { char ->
                    char.uppercase(locale)
                }
        }

        val last30Days = (29 downTo 0).map {
            today.minusDays(it.toLong())
        }

        // 30 dana podijeljeno u 7 stupaca

        val groups = listOf(
            4, 4, 4, 4, 4, 4, 6
        )

        var offset = 0

        val dateGroups = groups.map { count ->

            last30Days.subList(
                offset,
                offset + count
            ).also {
                offset += count
            }
        }

        val activity30Days = dateGroups.map { dates ->
            dates.sumOf { date ->
                activityMap[date.toString()] ?: 0
            }
        }

        val activity30Labels = dateGroups.map { dates ->
            "${dates.first().dayOfMonth}–" +
                    "${dates.last().dayOfMonth}"
        }

        // -----------------------------------
        // UI STATE
        // -----------------------------------

        StatisticsUiState(
            isLoading = false,

            totalQuestions = totalQuestions,
            masteredQuestions = masteredQuestions,
            learningQuestions = learningQuestions,
            wrongQuestions = wrongQuestions,
            unansweredQuestions = unansweredQuestions,

            completedTests = completedTests,
            passedTests = passedTests,
            accuracy = accuracy,
            learningTime = learningTime,

            activity7Days = activity7Days,
            activity30Days = activity30Days,

            activity7Labels = activity7Labels,
            activity30Labels = activity30Labels,

            testResults = testResults,
            recentAttempts = recentAttempts
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StatisticsUiState()
    )

    fun resetStatistics() {
        viewModelScope.launch {
            repository.resetStatistics()
        }
    }

    private fun calculatePercentage(
        earnedPoints: Int,
        totalPoints: Int
    ): Int {

        if (totalPoints <= 0) return 0

        return (
                earnedPoints.toDouble() /
                        totalPoints * 100
                ).roundToInt().coerceIn(0, 100)
    }

    private fun formatLearningTime(
        seconds: Long
    ): String {

        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60

        return when {
            hours > 0 -> "$hours h $minutes min"
            minutes > 0 -> "$minutes min"
            seconds > 0 -> "< 1 min"
            else -> "0 min"
        }
    }

    private fun formatAttemptDate(
        timestamp: Long
    ): String {

        val dateTime = Instant
            .ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())

        val date = dateTime.toLocalDate()
        val today = LocalDate.now()

        val time = dateTime.format(
            DateTimeFormatter.ofPattern("HH:mm")
        )

        return when (date) {

            today -> "Danas, $time"

            today.minusDays(1) -> "Jučer, $time"

            else -> dateTime.format(
                DateTimeFormatter.ofPattern(
                    "dd.MM.yyyy. HH:mm",
                    locale
                )
            )
        }
    }
}