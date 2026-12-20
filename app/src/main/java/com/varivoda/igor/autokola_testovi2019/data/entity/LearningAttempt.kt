package com.varivoda.igor.autokola_testovi2019.data.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity
data class LearningAttempt(
    @PrimaryKey val id: String,
    val testId: Int,
    val startedAt: Long,
    val activeMillis: Long = 0,
    val finishedAt: Long? = null,
    val passed: Boolean = false,
    val questionCount: Int
)

@Entity(
    primaryKeys = ["attemptId", "questionId"],
    foreignKeys = [ForeignKey(
        entity = LearningAttempt::class,
        parentColumns = ["id"],
        childColumns = ["attemptId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class LearningAnswer(
    val attemptId: String,
    val questionId: Int,
    val correct: Boolean,
    val answeredAt: Long,
    val studyDay: String
)

data class AttemptWithAnswers(
    @Embedded val attempt: LearningAttempt,
    @Relation(parentColumn = "id", entityColumn = "attemptId")
    val answers: List<LearningAnswer>
)

data class Mistake(
    @Embedded val question: QuestionEntity,
    val wrongCount: Int
)
