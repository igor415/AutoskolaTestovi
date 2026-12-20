package com.varivoda.igor.autokola_testovi2019

import com.varivoda.igor.autokola_testovi2019.data.entity.AttemptWithAnswers
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAnswer
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAttempt
import com.varivoda.igor.autokola_testovi2019.data.model.learningStatistics
import com.varivoda.igor.autokola_testovi2019.data.model.studyDay
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar

class LearningStatisticsTest {
    @Test
    fun latestAnswerControlsMasteryAndOnlyCompletedAttemptsCountTowardsScores() {
        val day = Calendar.getInstance().apply { set(2026, Calendar.DECEMBER, 9, 12, 0, 0) }
        val yesterday = day.timeInMillis
        day.add(Calendar.DAY_OF_YEAR, 1)
        val today = day.timeInMillis
        val completed = LearningAttempt("completed", 1, yesterday, 3000, yesterday + 3000, true, 2)
        val inProgress = LearningAttempt("partial", 1, today, 1000, questionCount = 2)
        val attempts = listOf(
            AttemptWithAnswers(completed, listOf(
                LearningAnswer(completed.id, 1, false, yesterday + 1000, studyDay(yesterday)),
                LearningAnswer(completed.id, 2, true, yesterday + 2000, studyDay(yesterday))
            )),
            AttemptWithAnswers(inProgress, listOf(
                LearningAnswer(inProgress.id, 1, true, today + 1000, studyDay(today))
            ))
        )

        val stats = attempts.learningStatistics(today + 2000)

        assertEquals(2, stats.mastered)
        assertEquals(0, stats.needsPractice)
        assertEquals(1, stats.finished.size)
        assertEquals(1, stats.passed)
        assertEquals(1, stats.bestScore)
        assertEquals(50.0, stats.averageAccuracy!!, 0.001)
        assertEquals(4000L, stats.activeMillis)
        assertEquals(mapOf(studyDay(yesterday) to 2, studyDay(today) to 1), stats.dailyActivity)
        assertEquals(2, stats.streak)
    }
}
