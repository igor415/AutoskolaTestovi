package com.varivoda.igor.autokola_testovi2019.database

import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SmallTest
import androidx.test.platform.app.InstrumentationRegistry
import com.varivoda.igor.autokola_testovi2019.data.AppDatabase
import com.varivoda.igor.autokola_testovi2019.data.dao.QuestionDao
import com.varivoda.igor.autokola_testovi2019.data.dao.TestDao
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAnswer
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAttempt
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.TestEntity
import junit.framework.Assert.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runBlockingTest
import kotlinx.coroutines.test.runTest
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import java.util.UUID

@ExperimentalCoroutinesApi
@SmallTest
@RunWith(AndroidJUnit4::class)
class AppDatabaseTest {

    lateinit var appDatabase: AppDatabase
    lateinit var questionDao: QuestionDao
    lateinit var testDao: TestDao

    // Executes each task synchronously using Architecture Components.
    @get:Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    @Before
    fun setUpDb(){
        val applicationContext = ApplicationProvider.getApplicationContext<Context>()
        appDatabase = Room.inMemoryDatabaseBuilder(applicationContext,AppDatabase::class.java).allowMainThreadQueries().build()
        questionDao = appDatabase.questionDao
        testDao = appDatabase.testDao
    }

    @Test
    fun ifNoQuestionsForTestIdReturnEmptyList() = runTest{
        val list = questionDao.getAllQuestionsForTestId(1)
        assertEquals(list.isEmpty(), true)
    }

    @Test
    fun getAllAvailableTests() = runTest{
        testDao.insertTestEntity(TestEntity(1))
        testDao.insertTestEntity(TestEntity(2))
        assertThat(testDao.getAllTests(), hasSize(2))
    }

    @Test
    fun getChoicesFromFirstQuestionAndSplitThemByDelimiter() = runTest{
        testDao.insertTestEntity(TestEntity(1))
        questionDao.insertQuestionEntity(QuestionEntity(1,1,1,"Pitanje","null",
        "prvo#drugo#trece","trece"))
        val first = questionDao.getAllQuestionsForTestId(1).first()
        val choices = first.choices.split("#")
        assertThat(choices, hasSize(3))
    }

    @Test
    fun insertQuestionAndGetItFromDb() = runTest {
        testDao.insertTestEntity(TestEntity(1))
        questionDao.insertQuestionEntity(QuestionEntity(1,1,1,"Pitanje","null",
            "prvo#drugo#trece","trece"))
        val first = questionDao.getAllQuestionsForTestId(1).first()
        assertThat<QuestionEntity>(first as QuestionEntity, notNullValue())
        assertThat(first.correctAnswer, `is`("trece"))
        assertThat(first.imageResource, `is`("null"))
        assertThat(first.questionText, `is`("Pitanje"))
    }

    @Test
    fun migrationFrom9PreservesQuestionsAndRecordsLearning() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val name = "learning-migration-${UUID.randomUUID()}.db"
        try {
            context.openOrCreateDatabase(name, Context.MODE_PRIVATE, null).use { db ->
                db.execSQL("CREATE TABLE TestEntity (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)")
                db.execSQL("""
                    CREATE TABLE QuestionEntity (
                        databaseId INTEGER NOT NULL PRIMARY KEY, testId INTEGER NOT NULL,
                        ordinalNumber INTEGER NOT NULL, questionText TEXT NOT NULL,
                        imageResource TEXT NOT NULL, choices TEXT NOT NULL, correctAnswer TEXT NOT NULL
                    )
                """.trimIndent())
                db.execSQL("INSERT INTO TestEntity VALUES (1)")
                db.execSQL("INSERT INTO QuestionEntity VALUES (1, 1, 1, 'Pitanje', 'null', 'A#B#C', '1,0,1')")
                db.version = 9
            }

            val migrated = Room.databaseBuilder(context, AppDatabase::class.java, name)
                .addMigrations(AppDatabase.MIGRATION_9_10).build()
            try {
                assertEquals(1, migrated.questionDao.getAllQuestionsForTestId(1).size)
                val dao = migrated.learningDao
                val attempt = LearningAttempt("attempt-1", 1, 1000, questionCount = 1)
                val answer = LearningAnswer(attempt.id, 1, false, 2000, "2026-12-10")
                dao.record(attempt.copy(activeMillis = 1000), answer)
                dao.record(attempt.copy(activeMillis = 2000, finishedAt = 3000), null)
                dao.record(attempt.copy(activeMillis = 1000), answer)

                val result = dao.observeAttempts().first().single()
                assertEquals(2000L, result.attempt.activeMillis)
                assertEquals(3000L, result.attempt.finishedAt)
                assertEquals(listOf(answer), result.answers)
                assertEquals(1, dao.observeMistakes().first().single().wrongCount)
            } finally {
                migrated.close()
            }
        } finally {
            context.deleteDatabase(name)
        }
    }

    @After
    @Throws(IOException::class)
    fun closeDb(){
        appDatabase.close()
    }
}