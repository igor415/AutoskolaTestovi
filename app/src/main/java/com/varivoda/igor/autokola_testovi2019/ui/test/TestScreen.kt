package com.varivoda.igor.autokola_testovi2019.ui.test

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AnimatedQuestionContent

@Composable
fun TestScreen(
    uiState: TestUiState,
    onStartClick: () -> Unit = {},
    onAnswerSelected: (Int, Boolean) -> Unit = { _, _ -> },
    onConfirmClick: () -> Unit = {},
    onCloseClick: () -> Unit = {}
) {

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        bottomBar = {

            when {

                uiState.isFinished -> {

                    ExamBottomButton(
                        text = "Povratak na testove",
                        onClick = onCloseClick
                    )
                }

                !uiState.isStarted -> {

                    ExamBottomButton(
                        text = "Započni ispit",
                        icon = Icons.Default.PlayArrow,
                        enabled = !uiState.isLoading,
                        onClick = onStartClick
                    )
                }

                else -> {

                    ExamBottomButton(
                        text = when {
                            !uiState.isAnswerConfirmed ->
                                "Potvrdi odgovor"

                            uiState.isLastQuestion ->
                                "Završi ispit"

                            else ->
                                "Sljedeće pitanje"
                        },

                        icon = if (uiState.isAnswerConfirmed)
                            Icons.Default.ArrowForward
                        else
                            Icons.Default.Check,

                        enabled = uiState.remainingSeconds > 0 &&
                                !uiState.isLoading &&
                                (
                                        uiState.isAnswerConfirmed ||
                                                uiState.selectedAnswers.isNotEmpty()
                                        ),

                        onClick = onConfirmClick
                    )
                }
            }
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when {

                uiState.isFinished -> {

                    ExamResultScreenWithAnimation(
                        uiState = uiState,
                        onCloseClick = onCloseClick
                    )
                }

                uiState.isLoading -> {

                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = AdvicePrimary
                    )
                }

                !uiState.isStarted -> {

                    ExamInstructionsScreen(
                        uiState = uiState,
                        onCloseClick = onCloseClick
                    )
                }

                else -> {

                    val activeQuestionNumber = rememberUpdatedState(
                        uiState.currentQuestionNumber
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        // NAPREDAK OSTАJE NA MJESTU

                        ExamProgressCard(uiState)

                        // ANIMACIJA PITANJA I ODGOVORA

                        AnimatedQuestionContent(
                            question = uiState,
                            questionKey = { it.currentQuestionNumber },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) { animatedUiState ->

                            key(animatedUiState.currentQuestionNumber) {

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .verticalScroll(rememberScrollState()),
                                    verticalArrangement = Arrangement.spacedBy(14.dp)
                                ) {

                                    ExamQuestionCard(animatedUiState)

                                    Text(
                                        text = "Odaberi sve točne odgovore.",
                                        color = AdviceSecondaryText,
                                        fontSize = 14.sp
                                    )

                                    animatedUiState.choices.forEachIndexed { index, answer ->

                                        if (answer.isNotBlank()) {

                                            ExamAnswerCard(
                                                answer = answer,
                                                index = index,

                                                isSelected = index in
                                                        animatedUiState.selectedAnswers,

                                                isCorrect = index in
                                                        animatedUiState.correctAnswers,

                                                isConfirmed =
                                                    animatedUiState.isAnswerConfirmed,

                                                enabled =
                                                    animatedUiState.remainingSeconds > 0 &&
                                                            animatedUiState.currentQuestionNumber ==
                                                            activeQuestionNumber.value,

                                                onClick = {
                                                    if (
                                                        animatedUiState.currentQuestionNumber ==
                                                        activeQuestionNumber.value
                                                    ) {
                                                        onAnswerSelected(
                                                            index,
                                                            index !in animatedUiState.selectedAnswers
                                                        )
                                                    }
                                                }
                                            )
                                        }
                                    }

                                    if (animatedUiState.isAnswerConfirmed) {

                                        ExamFeedbackCard(
                                            isCorrect =
                                                animatedUiState.isCurrentAnswerCorrect,

                                            message =
                                                animatedUiState.feedbackMessage.orEmpty()
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}