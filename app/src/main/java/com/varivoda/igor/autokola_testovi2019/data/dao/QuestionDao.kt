package com.varivoda.igor.autokola_testovi2019.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity

@Dao
interface QuestionDao{

    @Insert
    suspend fun insertQuestionEntity(questionEntity: QuestionEntity)

    @Query("SELECT * FROM QuestionEntity WHERE testId = :id")
    suspend fun getAllQuestionsForTestId(id: Int): List<QuestionEntity>

    @Query("""
    SELECT * FROM QuestionEntity
    ORDER BY databaseId ASC
    LIMIT 1 OFFSET :offset
""")
    suspend fun getDailyQuestion(offset: Int): QuestionEntity?

    @Query("SELECT COUNT(*) FROM QuestionEntity")
    suspend fun getQuestionsCount(): Int

    @Query("SELECT COUNT(DISTINCT testId) FROM QuestionEntity")
    suspend fun getTestsCount(): Int

    @Query(
        """
    SELECT * FROM QuestionEntity
    WHERE ordinalNumber BETWEEN 20 AND 23
    AND databaseId IN (
        SELECT MIN(databaseId)
        FROM QuestionEntity
        WHERE ordinalNumber BETWEEN 20 AND 23
        GROUP BY imageResource,
                 questionText,
                 choices,
                 correctAnswer
    )
    ORDER BY testId ASC, ordinalNumber ASC
    """
    )
    suspend fun getCrossroadQuestions(): List<QuestionEntity>
}