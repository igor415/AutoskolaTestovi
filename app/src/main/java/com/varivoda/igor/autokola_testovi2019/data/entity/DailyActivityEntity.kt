package com.varivoda.igor.autokola_testovi2019.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_activity")
data class DailyActivityEntity(

    @PrimaryKey
    val date: String,

    val answeredQuestions: Int = 0,

    val correctAnswers: Int = 0,

    val incorrectAnswers: Int = 0
)