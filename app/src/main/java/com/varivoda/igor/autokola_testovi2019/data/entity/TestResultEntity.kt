package com.varivoda.igor.autokola_testovi2019.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "test_results")
data class TestResultEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val testId: Int,

    val correctAnswers: Int,

    val incorrectAnswers: Int,

    val earnedPoints: Int,

    val totalPoints: Int,

    val isPassed: Boolean,

    val durationInSeconds: Long,

    val completedAt: Long = System.currentTimeMillis()
)