package com.varivoda.igor.autokola_testovi2019.data.repo

import com.varivoda.igor.autokola_testovi2019.data.AppDatabase
import com.varivoda.igor.autokola_testovi2019.data.dao.QuestionDao
import com.varivoda.igor.autokola_testovi2019.data.dao.TestDao
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.TestEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainRepository(private val testDao: TestDao,
                     private val questionDao: QuestionDao) : MainRepositoryInterface {


    override suspend fun getAllTests(): MutableList<TestEntity>{
        return testDao.getAllTests().toMutableList()
    }

    override suspend fun getQuestionListForTestId(testId: Int): List<QuestionEntity> {
        return questionDao.getAllQuestionsForTestId(testId)
    }

    override suspend fun getDailyQuestion(
        offset: Int
    ): QuestionEntity? {
        return questionDao.getDailyQuestion(offset)
    }

    override suspend fun getQuestionsCount(): Int {
        return questionDao.getQuestionsCount()
    }

    override suspend fun getTestsCount(): Int {
        return questionDao.getTestsCount()
    }

    override suspend fun getCrossroadQuestions(): List<QuestionEntity> {
        return questionDao.getCrossroadQuestions()
    }
}