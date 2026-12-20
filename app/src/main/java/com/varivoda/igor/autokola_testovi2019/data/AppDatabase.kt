package com.varivoda.igor.autokola_testovi2019.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.varivoda.igor.autokola_testovi2019.data.dao.QuestionDao
import com.varivoda.igor.autokola_testovi2019.data.dao.StatisticsDao
import com.varivoda.igor.autokola_testovi2019.data.dao.TestDao
import com.varivoda.igor.autokola_testovi2019.data.entity.DailyActivityEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAnswer
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAttempt
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.QuestionStatisticsEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.TestEntity
import com.varivoda.igor.autokola_testovi2019.data.entity.TestResultEntity
import com.varivoda.igor.autokola_testovi2019.data.model.InitialDatabaseData

@Database(
    entities = [TestEntity::class, QuestionEntity::class,
        QuestionStatisticsEntity::class,
        TestResultEntity::class,
        DailyActivityEntity::class],
    version = 10,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract val testDao: TestDao
    abstract val questionDao: QuestionDao
    abstract val statisticsDao: StatisticsDao

    companion object {
        // Add missing catalog entries and apply the seven corrections for version 9.
        val MIGRATION_8_9 = object : Migration(8, 9) {
            override fun migrate(db: SupportSQLiteDatabase) {
                InitialDatabaseData().fill(db)

                db.execSQL("UPDATE QuestionEntity SET choices = 'uzdužni dio kolnika namijenjen za promet vozila u jednom smjeru, s jednom prometnom trakom ili više prometnih traka#obilježeni ili neobilježeni dio kolnika čija je širina dovoljna za nesmetan promet jednog reda vozila u jednom smjeru', correctAnswer = '1,0,0' WHERE databaseId = 39")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Na kojoj se najmanjoj propisanoj udaljenosti od zaustavljenog vozila postavlja sigurnosni trokut na cesti izvan naselja?', choices = '50 metara#150 metara#100 metara', correctAnswer = '0,0,1' WHERE databaseId = 111")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Kada se smiju koristiti stražnja svjetla za maglu?', choices = 'po magli ili u slučaju smanjene vidljivosti#tijekom svake vožnje noću#uvijek za vrijeme vožnje', correctAnswer = '1,0,0' WHERE databaseId = 182")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Kojom najvećom dopuštenom brzinom smije voziti mladi vozač B kategorije na autocesti ako prometnim znakom nije drukčije određeno?', choices = '120 km na sat#110 km na sat#130 km na sat', correctAnswer = '0,0,1' WHERE databaseId = 241")
                db.execSQL("UPDATE QuestionEntity SET correctAnswer = '1,0,1' WHERE databaseId = 315")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Smije li se dijete prevoziti na prednjem sjedalu u sigurnosnoj sjedalici okrenutoj suprotno od smjera vožnje ako je prednji zračni jastuk aktiviran?', choices = 'smije#ne smije#smije ako je dijete vezano sigurnosnim pojasom', correctAnswer = '0,1,0' WHERE databaseId = 355")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Koja svjetla moraju biti upaljena na osobnom automobilu za vrijeme vožnje danju od 1. studenoga do 31. ožujka?', choices = 'duga svjetla#pozicijska svjetla#dnevna ili kratka svjetla', correctAnswer = '0,0,1' WHERE databaseId = 381")
                db.execSQL("UPDATE QuestionEntity SET choices = 'samo vozač i suvozač#vozač i svi putnici#isključivo vozač', correctAnswer = '0,1,0' WHERE databaseId = 350")
                db.execSQL("UPDATE QuestionEntity SET choices = 'sigurnosni trokut#reflektirajući prsluk#uže za vuču', correctAnswer = '1,1,0' WHERE databaseId = 347")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Što za vas znači istodobno upaljeno crveno i žuto svjetlo na semaforu?', choices = 'dopušten prolazak kroz raskrižje ako nema drugih vozila#slobodan prolazak kroz raskrižje#zabranu prolaska', correctAnswer = '0,0,1' WHERE databaseId = 229")
                db.execSQL("UPDATE QuestionEntity SET choices = 'vozila s prednošću prolaska#vozila javnog prijevoza putnika#vozila koja nailaze s desne strane', correctAnswer = '1,0,1' WHERE databaseId = 209")
                db.execSQL("UPDATE QuestionEntity SET questionText = 'Kako ćete postupiti ako tijekom požara na vozilu ne možete sigurno napustiti tunel vozilom?', choices = 'zaustaviti vozilo i isključiti motor#ako se požar ne može ugasiti, napustiti vozilo i krenuti prema izlazu za nuždu#ostati u vozilu i čekati dolazak pomoći', correctAnswer = '1,1,0' WHERE databaseId = 205")
                db.execSQL("UPDATE QuestionEntity SET choices = 'jasnim i pravodobnim upozorenjem dajući im znak pomoću pokazivača smjera#naizmjeničnim davanjem zvučnog signala#ne treba ih obavješćivati dajući znak' WHERE databaseId = 130")
                db.execSQL("UPDATE QuestionEntity SET correctAnswer = '1,0,1' WHERE databaseId = 51")
            }
        }

        val MIGRATION_9_10 = object : Migration(9, 10) {

            override fun migrate(db: SupportSQLiteDatabase) {

                db.execSQL(
                    """
            CREATE TABLE IF NOT EXISTS question_statistics (
                questionId INTEGER NOT NULL,
                correctCount INTEGER NOT NULL,
                incorrectCount INTEGER NOT NULL,
                consecutiveCorrectCount INTEGER NOT NULL,
                lastAnswerCorrect INTEGER,
                lastAnsweredAt INTEGER NOT NULL,
                PRIMARY KEY (questionId)
            )
            """.trimIndent()
                )

                db.execSQL(
                    """
            CREATE TABLE IF NOT EXISTS test_results (
                id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                testId INTEGER NOT NULL,
                correctAnswers INTEGER NOT NULL,
                incorrectAnswers INTEGER NOT NULL,
                earnedPoints INTEGER NOT NULL,
                totalPoints INTEGER NOT NULL,
                isPassed INTEGER NOT NULL,
                durationInSeconds INTEGER NOT NULL,
                completedAt INTEGER NOT NULL
            )
            """.trimIndent()
                )

                db.execSQL(
                    """
            CREATE TABLE IF NOT EXISTS daily_activity (
                date TEXT NOT NULL,
                answeredQuestions INTEGER NOT NULL,
                correctAnswers INTEGER NOT NULL,
                incorrectAnswers INTEGER NOT NULL,
                PRIMARY KEY (date)
            )
            """.trimIndent()
                )
            }
        }

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            synchronized(this) {
                var instance = INSTANCE

                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "autoskolaNova.db"
                    ).addCallback(object: RoomDatabase.Callback(){
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            InitialDatabaseData().fill(db)
                        }


                    })
                        .addMigrations(MIGRATION_8_9, MIGRATION_9_10)
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }

}
