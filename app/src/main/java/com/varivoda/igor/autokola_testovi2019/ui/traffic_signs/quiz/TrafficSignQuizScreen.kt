package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignImage
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsLoading
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsMessage

@Composable
fun TrafficSignsQuizScreen(
    uiState: TrafficSignsQuizUiState,
    onAnswerClick: (Int) -> Unit = {},
    onNextClick: () -> Unit = {},
    onRestartClick: () -> Unit = {},
    onCloseClick: () -> Unit = {},
    onRequestExitConfirmation: () -> Unit = {}
) {

    val question = uiState.currentQuestion

    val requestExit: () -> Unit = {

        if (
            uiState.isFinished ||
            uiState.isLoading ||
            question == null
        ) {
            onCloseClick()
        } else {
            onRequestExitConfirmation()
        }
    }

    BackHandler {
        requestExit()
    }

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        bottomBar = {

            if (!uiState.isFinished && question != null) {

                TrafficSignsQuizBottomBar(
                    enabled = uiState.isAnswerConfirmed,
                    isLastQuestion = uiState.isLastQuestion,
                    onNextClick = onNextClick
                )
            }
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when {

                uiState.isLoading -> {

                    TrafficSignsLoading()
                }

                uiState.errorMessage != null -> {

                    TrafficSignsMessage(
                        message = uiState.errorMessage,
                        onBackClick = onCloseClick
                    )
                }

                uiState.isFinished -> {

                    TrafficSignsQuizResultScreen(
                        uiState = uiState,
                        onRestartClick = onRestartClick,
                        onCloseClick = onCloseClick
                    )
                }

                question != null -> {

                    key(question.sign.code) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                                .padding(16.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(14.dp)
                        ) {

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Text(
                                    text = "Kviz prometnih znakova",
                                    color = AdvicePrimary,
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )

                                IconButton(onClick = requestExit) {

                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Zatvori",
                                        tint = AdvicePrimary
                                    )
                                }
                            }

                            TrafficSignsQuizProgressCard(
                                uiState = uiState
                            )

                            TrafficSignsQuizQuestionCard(
                                question = question
                            )

                            Text(
                                text = "Odaberi točan odgovor.",
                                color = AdviceSecondaryText,
                                fontSize = 14.sp
                            )

                            question.answers.forEachIndexed { index, answer ->

                                TrafficSignsQuizAnswerCard(
                                    index = index,
                                    answer = answer,

                                    isSelected =
                                        uiState.selectedAnswerIndex == index,

                                    isCorrect =
                                        question.correctAnswerIndex == index,

                                    isConfirmed =
                                        uiState.isAnswerConfirmed,

                                    onClick = {
                                        onAnswerClick(index)
                                    }
                                )
                            }

                            if (uiState.isAnswerConfirmed) {

                                val isCorrect =
                                    uiState.selectedAnswerIndex ==
                                            question.correctAnswerIndex

                                Text(
                                    text = if (isCorrect)
                                        "Točan odgovor!"
                                    else
                                        "Netočan odgovor.",
                                    color = if (isCorrect)
                                        Color(0xFF16A34A)
                                    else
                                        Color(0xFFDC2626),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }


}

@Composable
private fun TrafficSignsQuizProgressCard(
    uiState: TrafficSignsQuizUiState
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = AdvicePrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Pitanje ${uiState.currentIndex + 1} od ${uiState.totalQuestions}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "${uiState.percentage}%",
                    color = AdviceYellow,
                    fontWeight = FontWeight.Bold
                )
            }

            LinearProgressIndicator(
                progress = { uiState.progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(8.dp)),
                color = AdviceYellow,
                trackColor = Color(0xFF304763)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "✓ ${uiState.correctCount} točnih",
                    color = Color(0xFF86EFAC),
                    fontSize = 13.sp
                )

                Text(
                    text = "✕ ${uiState.incorrectCount} netočnih",
                    color = Color(0xFFFCA5A5),
                    fontSize = 13.sp
                )
            }
        }
    }
}