package com.varivoda.igor.autokola_testovi2019.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.varivoda.igor.autokola_testovi2019.data.entity.DailyActivityEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.MistakeQuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionStatisticsEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.TestResultEntity
import kotlinx.coroutines.flow.Flow

@Dao
abstract class StatisticsDao {

    // ----------------------------------------
    // STATISTIKA PITANJA
    // ----------------------------------------

    @Query("SELECT * FROM question_statistics")
    abstract fun observeQuestionStatistics():
            Flow<List<QuestionStatisticsEntity>>

    @Query("""
        SELECT * FROM question_statistics
        WHERE questionId = :questionId
    """)
    abstract suspend fun getQuestionStatistics(
        questionId: Int
    ): QuestionStatisticsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun saveQuestionStatistics(
        statistics: QuestionStatisticsEntity
    )

    @Query("""
        SELECT questionId FROM question_statistics
        WHERE lastAnswerCorrect = 0
    """)
    abstract fun observeWrongQuestionIds(): Flow<List<Int>>

    @Query("""
        SELECT questionId FROM question_statistics
        WHERE consecutiveCorrectCount >= 1
    """)
    abstract fun observeMasteredQuestionIds(): Flow<List<Int>>

    // ----------------------------------------
    // REZULTATI TESTOVA
    // ----------------------------------------

    @Insert
    abstract suspend fun insertTestResult(
        result: TestResultEntity
    )

    @Query("""
        SELECT * FROM test_results
        ORDER BY completedAt DESC
    """)
    abstract fun observeTestResults():
            Flow<List<TestResultEntity>>

    @Query("""
        SELECT * FROM test_results
        WHERE testId = :testId
        ORDER BY completedAt DESC
    """)
    abstract fun observeTestResultsById(
        testId: Int
    ): Flow<List<TestResultEntity>>

    @Query("""
        SELECT * FROM test_results
        ORDER BY completedAt DESC
        LIMIT :limit
    """)
    abstract fun observeRecentAttempts(
        limit: Int = 5
    ): Flow<List<TestResultEntity>>

    // ----------------------------------------
    // DNEVNA AKTIVNOST
    // ----------------------------------------

    @Query("""
        SELECT * FROM daily_activity
        WHERE date = :date
    """)
    abstract suspend fun getDailyActivity(
        date: String
    ): DailyActivityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun saveDailyActivity(
        activity: DailyActivityEntity
    )

    @Query("""
        SELECT * FROM daily_activity
        WHERE date BETWEEN :startDate AND :endDate
        ORDER BY date ASC
    """)
    abstract fun observeDailyActivity(
        startDate: String,
        endDate: String
    ): Flow<List<DailyActivityEntity>>

    // ----------------------------------------
    // SPREMANJE ODGOVORA
    // ----------------------------------------

    @Transaction
    open suspend fun recordAnswer(
        questionId: Int,
        isCorrect: Boolean,
        date: String
    ) {

        val current = getQuestionStatistics(questionId)
            ?: QuestionStatisticsEntity(
                questionId = questionId
            )

        saveQuestionStatistics(
            current.copy(

                correctCount = current.correctCount +
                        if (isCorrect) 1 else 0,

                incorrectCount = current.incorrectCount +
                        if (isCorrect) 0 else 1,

                consecutiveCorrectCount = if (isCorrect) {
                    current.consecutiveCorrectCount + 1
                } else {
                    0
                },

                lastAnswerCorrect = isCorrect,

                lastAnsweredAt = System.currentTimeMillis()
            )
        )

        val activity = getDailyActivity(date)
            ?: DailyActivityEntity(date = date)

        saveDailyActivity(
            activity.copy(

                answeredQuestions =
                    activity.answeredQuestions + 1,

                correctAnswers = activity.correctAnswers +
                        if (isCorrect) 1 else 0,

                incorrectAnswers = activity.incorrectAnswers +
                        if (isCorrect) 0 else 1
            )
        )
    }

    // ----------------------------------------
    // BRISANJE STATISTIKE
    // ----------------------------------------

    @Query("DELETE FROM question_statistics")
    abstract suspend fun deleteQuestionStatistics()

    @Query("DELETE FROM test_results")
    abstract suspend fun deleteTestResults()

    @Query("DELETE FROM daily_activity")
    abstract suspend fun deleteDailyActivity()

    @Transaction
    open suspend fun resetStatistics() {

        deleteQuestionStatistics()

        deleteTestResults()

        deleteDailyActivity()
    }

    @Query("""
    SELECT
        q.databaseId AS questionId,
        q.testId,
        q.ordinalNumber,
        q.questionText,
        q.imageResource,
        q.choices,
        q.correctAnswer,
        s.incorrectCount,
        s.lastAnsweredAt
    FROM QuestionEntity q
    INNER JOIN question_statistics s
        ON q.databaseId = s.questionId
    WHERE s.lastAnswerCorrect = 0
    ORDER BY q.testId ASC, q.ordinalNumber ASC
""")
    abstract fun observeMistakeQuestions(): Flow<List<MistakeQuestionEntity>>


    @Query("""
    SELECT COUNT(*)
    FROM question_statistics
    WHERE incorrectCount > 0
        AND lastAnswerCorrect = 1
""")
    abstract fun observeCorrectedQuestionsCount(): Flow<Int>

}