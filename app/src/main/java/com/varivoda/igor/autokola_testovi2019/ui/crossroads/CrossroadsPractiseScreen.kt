package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.varivoda.igor.autokola_testovi2019.ui.test.ExamBottomButton
import com.varivoda.igor.autokola_testovi2019.ui.test.ExamAnswerCard
import com.varivoda.igor.autokola_testovi2019.ui.test.ExamFeedbackCard

val PracticeBackground = Color(0xFFF4F6F9)
val PracticePrimary = Color(0xFF0C2345)
val PracticeYellow = Color(0xFFFDE047)
val PracticeSecondary = Color(0xFF64748B)
val PracticeGreen = Color(0xFF16A34A)
val PracticeRed = Color(0xFFDC2626)

@Composable
fun CrossroadsPracticeScreen(
    uiState: CrossroadsPracticeUiState,
    onAnswerSelected: (Int) -> Unit,
    onConfirmClick: () -> Unit,
    onNextClick: () -> Unit,
    onRepeatMistakesClick: () -> Unit,
    onRestartClick: () -> Unit,
    onRetryClick: () -> Unit,
    onBackClick: () -> Unit,
    onRequestExitConfirmation: () -> Unit
) {

    val question = uiState.currentQuestion

    val requestExit: () -> Unit = {

        if (!uiState.isSaving) {

            if (
                uiState.isFinished ||
                uiState.isLoading ||
                question == null
            ) {
                onBackClick()
            } else {
                onRequestExitConfirmation()
            }
        }
    }

    BackHandler {
        requestExit()
    }

    Scaffold(
        containerColor = PracticeBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        bottomBar = {

            if (
                !uiState.isLoading &&
                !uiState.isFinished &&
                question != null
            ) {

                ExamBottomButton(
                    text = when {

                        uiState.isSaving ->
                            "Spremanje odgovora..."

                        !uiState.isAnswerConfirmed ->
                            "Potvrdi odgovor"

                        uiState.isLastQuestion ->
                            "Završi vježbanje"

                        else ->
                            "Sljedeće pitanje"
                    },

                    icon = if (uiState.isAnswerConfirmed) {
                        Icons.AutoMirrored.Filled.ArrowForward
                    } else {
                        Icons.Outlined.Check
                    },

                    enabled = !uiState.isSaving &&
                            (
                                    uiState.isAnswerConfirmed ||
                                            uiState.canConfirm
                                    ),

                    onClick = {

                        if (uiState.isAnswerConfirmed) {
                            onNextClick()
                        } else {
                            onConfirmClick()
                        }
                    }
                )
            }
        }

    ) { paddingValues ->

        key(
            question?.id,
            uiState.isFinished,
            uiState.mode
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),

                verticalArrangement =
                    Arrangement.spacedBy(14.dp)
            ) {

                CrossroadsPracticeTitle(
                    title = uiState.mode.title,
                    onCloseClick = requestExit
                )

                when {

                    uiState.isLoading -> {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp),
                            contentAlignment = Alignment.Center
                        ) {

                            CircularProgressIndicator(
                                color = PracticePrimary
                            )
                        }
                    }

                    uiState.isFinished -> {

                        CrossroadsPracticeResult(
                            uiState = uiState,
                            onRepeatMistakesClick =
                                onRepeatMistakesClick,
                            onRestartClick = onRestartClick,
                            onBackClick = onBackClick
                        )
                    }

                    question == null -> {

                        CrossroadsPracticeEmpty(
                            message = uiState.errorMessage
                                ?: "Nema dostupnih raskrižja.",

                            isError =
                                uiState.errorMessage != null,

                            onRetryClick = onRetryClick,
                            onBackClick = onBackClick
                        )
                    }

                    else -> {

                        CrossroadsPracticeProgress(uiState)

                        CrossroadsPracticeQuestion(question)

                        Text(
                            text = "Odaberi točan odgovor ili odgovore.",
                            fontSize = 13.sp,
                            color = PracticeSecondary
                        )

                        question.choices.forEachIndexed {
                                index, answer ->

                            if (answer.isNotBlank()) {

                                ExamAnswerCard(
                                    answer = answer,
                                    index = index,

                                    isSelected =
                                        index in uiState.selectedAnswers,

                                    isCorrect =
                                        index in question.correctAnswers,

                                    isConfirmed =
                                        uiState.isAnswerConfirmed,

                                    enabled =
                                        !uiState.isSaving &&
                                                !uiState.isAnswerConfirmed,

                                    onClick = {
                                        onAnswerSelected(index)
                                    }
                                )
                            }
                        }

                        if (uiState.isAnswerConfirmed) {

                            val correctNumbers =
                                question.correctAnswers
                                    .sorted()
                                    .joinToString(", ") {
                                        (it + 1).toString()
                                    }

                            ExamFeedbackCard(
                                isCorrect = uiState.isAnswerCorrect,

                                message = if (
                                    uiState.isAnswerCorrect
                                ) {
                                    "Bravo! Točno si odgovorio."
                                } else {
                                    "Točan odgovor je pod: $correctNumbers"
                                }
                            )
                        }

                        uiState.errorMessage?.let { message ->

                            Text(
                                text = message,
                                color = PracticeRed,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }


}

@Composable
private fun CrossroadsPracticeTitle(
    title: String,
    onCloseClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PracticePrimary
            )

            Text(
                text = "Vježbaj svojim tempom",
                fontSize = 13.sp,
                color = PracticeSecondary
            )
        }

        IconButton(onClick = onCloseClick) {

            Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = "Zatvori",
                tint = PracticePrimary
            )
        }
    }
}

@Composable
private fun CrossroadsPracticeProgress(
    uiState: CrossroadsPracticeUiState
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = PracticePrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "PITANJE",
                        color = Color(0xFFCBD5E1),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "${uiState.currentQuestionNumber} / " +
                                "${uiState.totalQuestions}",

                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(
                    verticalArrangement =
                        Arrangement.spacedBy(6.dp)
                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically,

                        horizontalArrangement =
                            Arrangement.spacedBy(6.dp)
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.CheckCircle,

                            contentDescription = null,
                            tint = Color(0xFF86EFAC),
                            modifier = Modifier.size(18.dp)
                        )

                        Text(
                            text = "Točno: ${uiState.correctCount}",
                            color = Color(0xFF86EFAC),
                            fontSize = 14.sp
                        )
                    }

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically,

                        horizontalArrangement =
                            Arrangement.spacedBy(6.dp)
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.ErrorOutline,

                            contentDescription = null,
                            tint = Color(0xFFFCA5A5),
                            modifier = Modifier.size(18.dp)
                        )

                        Text(
                            text = "Netočno: ${uiState.incorrectCount}",
                            color = Color(0xFFFCA5A5),
                            fontSize = 14.sp
                        )
                    }
                }
            }

            LinearProgressIndicator(
                progress = { uiState.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = PracticeYellow,
                trackColor = Color(0xFF304763),
        drawStopIndicator = {}
            )
        }
    }
}

