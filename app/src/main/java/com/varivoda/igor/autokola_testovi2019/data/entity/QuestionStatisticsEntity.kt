package com.varivoda.igor.autokola_testovi2019.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "question_statistics")
data class QuestionStatisticsEntity(

    @PrimaryKey
    val questionId: Int,

    val correctCount: Int = 0,

    val incorrectCount: Int = 0,

    val consecutiveCorrectCount: Int = 0,

    val lastAnswerCorrect: Boolean? = null,

    val lastAnsweredAt: Long = 0L
)