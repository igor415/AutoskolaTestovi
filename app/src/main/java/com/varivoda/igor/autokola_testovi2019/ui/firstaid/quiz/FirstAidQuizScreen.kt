package com.varivoda.igor.autokola_testovi2019.ui.firstaid.quiz


import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal val QuizBackground = Color(0xFFF4F6F9)
internal val QuizPrimary = Color(0xFF0C2345)
internal val QuizYellow = Color(0xFFFDE047)
internal val QuizSecondary = Color(0xFF64748B)
internal val QuizGreen = Color(0xFF16A34A)
internal val QuizRed = Color(0xFFDC2626)

@Composable
fun FirstAidQuizScreen(
    uiState: FirstAidQuizUiState,
    onAnswerSelected: (Int) -> Unit,
    onConfirmClick: () -> Unit,
    onNextClick: () -> Unit,
    onRestartClick: () -> Unit,
    onRetryClick: () -> Unit,
    onBackClick: () -> Unit,
    onRequestExitConfirmation: () -> Unit
) {

    val requestExit: () -> Unit = {

        if (
            uiState.isFinished ||
            uiState.isLoading ||
            uiState.currentQuestion == null
        ) {
            onBackClick()
        } else {
            onRequestExitConfirmation()
        }
    }

    BackHandler {
        requestExit()
    }

    val question = uiState.currentQuestion

    Scaffold(
        containerColor = QuizBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {

            if (
                !uiState.isLoading &&
                !uiState.isFinished &&
                question != null
            ) {

                Surface(
                    color = Color.White,
                    shadowElevation = 4.dp
                ) {

                    Button(
                        onClick = {

                            if (uiState.isAnswerConfirmed) {
                                onNextClick()
                            } else {
                                onConfirmClick()
                            }
                        },
                        enabled = uiState.canConfirm ||
                                uiState.isAnswerConfirmed,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .heightIn(min = 54.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = QuizYellow,
                            contentColor = QuizPrimary
                        )
                    ) {

                        Text(
                            text = when {
                                !uiState.isAnswerConfirmed ->
                                    "Potvrdi odgovor"

                                uiState.isLastQuestion ->
                                    "Završi kviz"

                                else -> "Sljedeće pitanje"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    ) { paddingValues ->

        key(question?.id, uiState.isFinished) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Kviz znanja",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = QuizPrimary
                        )

                        Text(
                            text = "Provjeri znanje prve pomoći",
                            style = MaterialTheme.typography.bodyMedium,
                            color = QuizSecondary
                        )
                    }

                    IconButton(onClick = requestExit) {

                        Icon(
                            imageVector = Icons.Outlined.Close,
                            contentDescription = "Zatvori kviz",
                            tint = QuizPrimary
                        )
                    }
                }

                when {

                    uiState.isLoading -> {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = QuizPrimary
                            )
                        }
                    }

                    uiState.errorMessage != null -> {

                        Text(
                            text = uiState.errorMessage,
                            color = QuizRed
                        )

                        Button(onClick = onRetryClick) {
                            Text("Pokušaj ponovno")
                        }
                    }

                    uiState.isFinished -> {

                        FirstAidQuizResult(
                            uiState = uiState,
                            onRestartClick = onRestartClick,
                            onBackClick = onBackClick
                        )
                    }

                    question != null -> {

                        FirstAidQuizProgress(uiState)

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement =
                                    Arrangement.spacedBy(10.dp)
                            ) {

                                Text(
                                    text = question.category.title,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = QuizSecondary
                                )

                                Text(
                                    text = question.question,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = QuizPrimary
                                )
                            }
                        }

                        question.choices.forEachIndexed { index, answer ->

                            FirstAidQuizAnswerCard(
                                answer = answer,
                                isSelected =
                                    uiState.selectedAnswer == index,
                                isConfirmed =
                                    uiState.isAnswerConfirmed,
                                isCorrect =
                                    question.correctAnswer == index,
                                onClick = {
                                    onAnswerSelected(index)
                                }
                            )
                        }

                        if (uiState.isAnswerConfirmed) {

                            FirstAidQuizFeedback(
                                isCorrect = uiState.isAnswerCorrect,
                                explanation = question.explanation
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FirstAidQuizProgress(
    uiState: FirstAidQuizUiState
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = QuizPrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "PITANJE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFCBD5E1)
                    )

                    Text(
                        text = "${uiState.currentQuestionNumber} / " +
                                "${uiState.totalQuestions}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = "Točni odgovori",
                    tint = Color(0xFF86EFAC)
                )

                Text(
                    text = uiState.correctCount.toString(),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF86EFAC)
                )

                Spacer(Modifier.width(6.dp))

                Icon(
                    imageVector = Icons.Outlined.Cancel,
                    contentDescription = "Netočni odgovori",
                    tint = Color(0xFFFCA5A5)
                )

                Text(
                    text = uiState.incorrectCount.toString(),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFCA5A5)
                )
            }

            LinearProgressIndicator(
                progress = { uiState.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = QuizYellow,
                trackColor = Color.White.copy(alpha = 0.15f),
                drawStopIndicator = {}
            )
        }
    }
}

@Composable
private fun FirstAidQuizAnswerCard(
    answer: String,
    isSelected: Boolean,
    isConfirmed: Boolean,
    isCorrect: Boolean,
    onClick: () -> Unit
) {

    val backgroundColor = when {

        isConfirmed && isCorrect ->
            Color(0xFFDCFCE7)

        isConfirmed && isSelected ->
            Color(0xFFFEE2E2)

        isSelected ->
            Color(0xFFE8EFF8)

        else -> Color.White
    }

    val borderColor = when {

        isConfirmed && isCorrect -> QuizGreen

        isConfirmed && isSelected -> QuizRed

        isSelected -> QuizPrimary

        else -> Color(0xFFE2E8F0)
    }

    val icon = when {

        isConfirmed && isCorrect ->
            Icons.Outlined.CheckCircle

        isConfirmed && isSelected ->
            Icons.Outlined.Cancel

        isSelected ->
            Icons.Outlined.RadioButtonChecked

        else ->
            Icons.Outlined.RadioButtonUnchecked
    }

    Surface(
        onClick = onClick,
        enabled = !isConfirmed,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = backgroundColor,
        border = BorderStroke(
            width = 1.dp,
            color = borderColor
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 68.dp)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Icon(
                imageVector = icon,
                contentDescription = when {
                    isConfirmed && isCorrect -> "Točan odgovor"
                    isConfirmed && isSelected -> "Netočan odgovor"
                    isSelected -> "Odabrano"
                    else -> "Nije odabrano"
                },
                tint = borderColor,
                modifier = Modifier.size(26.dp)
            )

            Text(
                text = answer,
                style = MaterialTheme.typography.bodyLarge,
                color = QuizPrimary,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun FirstAidQuizFeedback(
    isCorrect: Boolean,
    explanation: String
) {

    val color = if (isCorrect) QuizGreen else QuizRed

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCorrect) {
                Color(0xFFDCFCE7)
            } else {
                Color(0xFFFEE2E2)
            }
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector = if (isCorrect) {
                        Icons.Outlined.CheckCircle
                    } else {
                        Icons.Outlined.Info
                    },
                    contentDescription = null,
                    tint = color
                )

                Text(
                    text = if (isCorrect) {
                        "Točan odgovor!"
                    } else {
                        "Netočan odgovor"
                    },
                    fontWeight = FontWeight.Bold,
                    color = color
                )
            }

            Text(
                text = explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF334155)
            )
        }
    }
}