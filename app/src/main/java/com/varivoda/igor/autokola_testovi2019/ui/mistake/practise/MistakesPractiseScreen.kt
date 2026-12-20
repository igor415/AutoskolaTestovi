package com.varivoda.igor.autokola_testovi2019.ui.mistake.practise

import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary


import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.*
// Dodaj importe za postojeće Advice boje.

private val PracticeGreen = Color(0xFF16A34A)
private val PracticeRed = Color(0xFFEF4444)
private val PracticeYellow = Color(0xFFFDE047)

@Composable
fun MistakesPracticeScreen(
    uiState: MistakesPracticeUiState,
    onAnswerSelected: (Int) -> Unit = {},
    onConfirmClick: () -> Unit = {},
    onNextClick: () -> Unit = {},
    onCloseClick: () -> Unit = {},
    onRequestExitConfirmation: () -> Unit = {},
    onRetryClick: () -> Unit = {}
) {

    val question = uiState.currentQuestion

    val requestExit: () -> Unit = {

        if (!uiState.isSaving) {

            if (
                uiState.isFinished ||
                uiState.questions.isEmpty()
            ) {
                onCloseClick()
            } else {
                onRequestExitConfirmation()
            }
        }
    }

    BackHandler {
        requestExit()
    }

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {

            if (
                !uiState.isLoading &&
                !uiState.isFinished &&
                uiState.currentQuestion != null
            ) {

                PracticeBottomBar(
                    isAnswerConfirmed =
                        uiState.isAnswerConfirmed,
                    isLastQuestion =
                        uiState.isLastQuestion,
                    isSaving = uiState.isSaving,
                    hasSelectedAnswers =
                        uiState.selectedAnswers.isNotEmpty(),
                    onConfirmClick = onConfirmClick,
                    onNextClick = onNextClick
                )
            }
        }
    ) { paddingValues ->

        when {

            uiState.isLoading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = AdvicePrimary
                    )
                }
            }

            uiState.isFinished -> {

                PracticeResultScreen(
                    correctCount = uiState.correctCount,
                    incorrectCount = uiState.incorrectCount,
                    onCloseClick = onCloseClick,
                    onRetryClick = onRetryClick
                )
            }

            question == null -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(24.dp),
                    horizontalAlignment =
                        Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = uiState.errorMessage
                            ?: "Nema pitanja za ponavljanje.",
                        color = AdvicePrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(20.dp))

                    if (uiState.errorMessage != null) {
                        Button(onClick = onRetryClick) {
                            Text("Pokušaj ponovno")
                        }
                    }

                    TextButton(onClick = onCloseClick) {
                        Text("Natrag")
                    }
                }
            }

            else -> {


                key(question.questionId) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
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
                                text = "Vježbanje pogrešaka",
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                color = AdvicePrimary,
                                modifier = Modifier.weight(1f)
                            )

                            IconButton(
                                onClick = requestExit,
                                enabled = !uiState.isSaving
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Zatvori",
                                    tint = AdvicePrimary
                                )
                            }
                        }

                        PracticeProgressCard(uiState)

                        PracticeQuestionCard(question)

                        Text(
                            text = "Odaberi sve točne odgovore.",
                            fontSize = 13.sp,
                            color = AdviceSecondaryText
                        )

                        question.choices.forEachIndexed {
                                index, answer ->

                            if (answer.isNotBlank()) {

                                PracticeAnswerCard(
                                    answer = answer,
                                    isSelected = index in
                                            uiState.selectedAnswers,
                                    isCorrect = index in
                                            question.correctIndexes,
                                    isConfirmed =
                                        uiState.isAnswerConfirmed,
                                    isSaving = uiState.isSaving,
                                    onClick = {
                                        onAnswerSelected(index)
                                    }
                                )
                            }
                        }

                        if (uiState.isAnswerConfirmed) {

                            PracticeFeedbackCard(
                                isCorrect =
                                    uiState.isAnswerCorrect == true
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