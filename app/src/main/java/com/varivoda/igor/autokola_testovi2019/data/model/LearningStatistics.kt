package com.varivoda.igor.autokola_testovi2019.data.model

import com.varivoda.igor.autokola_testovi2019.data.entity.AttemptWithAnswers
import java.util.Calendar

data class LearningStatistics(
    val mastered: Int,
    val needsPractice: Int,
    val finished: List<AttemptWithAnswers>,
    val passed: Int,
    val bestScore: Int?,
    val averageAccuracy: Double?,
    val activeMillis: Long,
    val dailyActivity: Map<String, Int>,
    val streak: Int
)

fun List<AttemptWithAnswers>.learningStatistics(now: Long): LearningStatistics {
    val answers = flatMap { it.answers }
    val latest = answers.groupBy { it.questionId }.values.map { history ->
        history.maxBy { it.answeredAt }
    }
    val finished = filter { it.attempt.finishedAt != null }
    val scores = finished.map { it.answers.count { answer -> answer.correct } }
    val dailyActivity = answers.groupingBy { it.studyDay }.eachCount().toSortedMap(reverseOrder())
    return LearningStatistics(
        mastered = latest.count { it.correct },
        needsPractice = latest.count { !it.correct },
        finished = finished,
        passed = finished.count { it.attempt.passed },
        bestScore = scores.maxOrNull(),
        averageAccuracy = if (finished.isEmpty()) null else finished.mapIndexed { index, attempt ->
            scores[index] * 100.0 / attempt.attempt.questionCount
        }.average(),
        activeMillis = sumOf { it.attempt.activeMillis },
        dailyActivity = dailyActivity,
        streak = currentStreak(now, dailyActivity.keys)
    )
}

private fun currentStreak(now: Long, days: Set<String>): Int {
    val day = Calendar.getInstance().apply { timeInMillis = now }
    if (studyDay(day.timeInMillis) !in days) day.add(Calendar.DAY_OF_YEAR, -1)
    var count = 0
    while (studyDay(day.timeInMillis) in days) {
        count++
        day.add(Calendar.DAY_OF_YEAR, -1)
    }
    return count
}
