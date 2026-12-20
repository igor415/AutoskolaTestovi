package com.varivoda.igor.autokola_testovi2019.data.repo

import com.varivoda.igor.autokola_testovi2019.data.dao.StatisticsDao
import com.varivoda.igor.autokola_testovi2019.data.entity.TestResultEntity
import java.time.LocalDate

class StatisticsRepository(
    private val dao: StatisticsDao
) {

    val questionStatistics =
        dao.observeQuestionStatistics()

    val testResults =
        dao.observeTestResults()

    val recentAttempts =
        dao.observeRecentAttempts()

    val wrongQuestionIds =
        dao.observeWrongQuestionIds()

    val masteredQuestionIds =
        dao.observeMasteredQuestionIds()

    suspend fun recordAnswer(
        questionId: Int,
        isCorrect: Boolean
    ) {
        dao.recordAnswer(
            questionId = questionId,
            isCorrect = isCorrect,
            date = LocalDate.now().toString()
        )
    }

    suspend fun saveTestResult(
        result: TestResultEntity
    ) {
        dao.insertTestResult(result)
    }

    fun observeActivity(days: Int) =
        dao.observeDailyActivity(
            startDate = LocalDate.now()
                .minusDays(days.toLong() - 1)
                .toString(),

            endDate = LocalDate.now().toString()
        )

    fun observeTestResults(testId: Int) =
        dao.observeTestResultsById(testId)

    suspend fun resetStatistics() {
        dao.resetStatistics()
    }

    val mistakeQuestions = dao.observeMistakeQuestions()

    val correctedQuestionsCount = dao.observeCorrectedQuestionsCount()
}