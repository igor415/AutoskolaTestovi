package com.varivoda.igor.autokola_testovi2019.data.repo

import android.util.Log
import com.varivoda.igor.autokola_testovi2019.data.dao.LearningDao
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAnswer
import com.varivoda.igor.autokola_testovi2019.data.entity.LearningAttempt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class LearningRecorder(private val dao: LearningDao) {
    fun record(attempt: LearningAttempt, answer: LearningAnswer? = null) {
        scope.launch {
            try {
                dao.record(attempt, answer)
            } catch (error: android.database.SQLException) {
                Log.e("LearningRecorder", "Unable to save learning activity", error)
            }
        }
    }

    private companion object {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    }
}
