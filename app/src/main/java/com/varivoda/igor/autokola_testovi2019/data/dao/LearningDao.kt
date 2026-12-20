package com.varivoda.igor.autokola_testovi2019.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.varivoda.igor.autokola_testovi2019.data.entity.AttemptWithAnswers
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAnswer
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAttempt
import com.varivoda.igor.autokola_testovi2019.data.entity.Mistake
import kotlinx.coroutines.flow.Flow

@Dao
interface LearningDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAttempt(attempt: LearningAttempt)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAnswer(answer: LearningAnswer)

    @Query("""
        UPDATE LearningAttempt
        SET activeMillis = MAX(activeMillis, :activeMillis),
            finishedAt = COALESCE(finishedAt, :finishedAt),
            passed = CASE WHEN :finishedAt IS NULL THEN passed ELSE :passed END
        WHERE id = :id
    """)
    suspend fun updateAttempt(id: String, activeMillis: Long, finishedAt: Long?, passed: Boolean)

    @Transaction
    suspend fun record(attempt: LearningAttempt, answer: LearningAnswer?) {
        insertAttempt(attempt)
        if (answer != null) insertAnswer(answer)
        updateAttempt(attempt.id, attempt.activeMillis, attempt.finishedAt, attempt.passed)
    }

    @Transaction
    @Query("SELECT * FROM LearningAttempt ORDER BY finishedAt DESC")
    fun observeAttempts(): Flow<List<AttemptWithAnswers>>

    @Query("""
        SELECT QuestionEntity.*, COUNT(*) AS wrongCount
        FROM QuestionEntity JOIN LearningAnswer ON databaseId = questionId
        WHERE correct = 0
        GROUP BY databaseId
        ORDER BY MAX(answeredAt) DESC, databaseId
    """)
    fun observeMistakes(): Flow<List<Mistake>>

    @Query("SELECT COUNT(*) FROM QuestionEntity")
    fun observeQuestionCount(): Flow<Int>
}
