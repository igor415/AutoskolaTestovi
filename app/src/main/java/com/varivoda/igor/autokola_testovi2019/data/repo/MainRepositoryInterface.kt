package com.varivoda.igor.autokola_testovi2019.data.repo

import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.TestEntity

interface MainRepositoryInterface {
    suspend fun getAllTests(): MutableList<TestEntity>
    suspend fun getQuestionListForTestId(testId: Int): List<QuestionEntity>
    suspend fun getDailyQuestion(offset: Int): QuestionEntity?

    suspend fun getQuestionsCount(): Int

    suspend fun getTestsCount(): Int

    suspend fun getCrossroadQuestions(): List<QuestionEntity>
}