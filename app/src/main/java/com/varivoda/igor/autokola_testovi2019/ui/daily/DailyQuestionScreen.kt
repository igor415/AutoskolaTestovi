package com.varivoda.igor.autokola_testovi2019.ui.daily

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.*
import com.varivoda.igor.autokola_testovi2019.ui.test.ExamAnswerCard
import com.varivoda.igor.autokola_testovi2019.ui.test.ExamBottomButton
import com.varivoda.igor.autokola_testovi2019.ui.test.ExamFeedbackCard
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun DailyQuestionScreen(
    uiState: DailyQuestionUiState,
    onAnswerSelected: (Int) -> Unit = {},
    onConfirmClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onRetryClick: () -> Unit = {}
) {

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        bottomBar = {

            if (!uiState.isLoading && uiState.questionId != 0) {

                ExamBottomButton(
                    text = when {

                        uiState.isAnswered ->
                            "Povratak na početnu"

                        uiState.isSaving ->
                            "Spremanje odgovora..."

                        else ->
                            "Potvrdi odgovor"
                    },

                    icon = if (uiState.isAnswered)
                        Icons.Default.Home
                    else
                        Icons.Default.Check,

                    enabled = uiState.isAnswered ||
                            uiState.canConfirm,

                    onClick = if (uiState.isAnswered)
                        onBackClick
                    else
                        onConfirmClick
                )
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            DailyQuestionTitle(onBackClick)

            when {

                uiState.isLoading -> {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color = AdvicePrimary
                        )
                    }
                }

                uiState.questionId == 0 -> {

                    Text(
                        text = uiState.errorMessage
                            ?: "Pitanje nije dostupno.",
                        color = Color(0xFFDC2626)
                    )

                    Button(onClick = onRetryClick) {
                        Text("Pokušaj ponovno")
                    }
                }

                else -> {

                    DailyQuestionHeader(uiState)

                    DailyQuestionCard(uiState)

                    Text(
                        text = if (uiState.isAnswered)
                            "Tvoj odgovor"
                        else
                            "Odaberi sve točne odgovore.",

                        color = AdviceSecondaryText,
                        fontSize = 14.sp
                    )

                    uiState.choices.forEachIndexed { index, answer ->

                        if (answer.isNotBlank()) {

                            ExamAnswerCard(
                                answer = answer,
                                index = index,

                                isSelected =
                                    index in uiState.selectedAnswers,

                                isCorrect =
                                    index in uiState.correctAnswers,

                                isConfirmed =
                                    uiState.isAnswered,

                                enabled =
                                    !uiState.isSaving,

                                onClick = {
                                    onAnswerSelected(index)
                                }
                            )
                        }
                    }

                    if (uiState.isAnswered) {

                        val correctNumbers =
                            uiState.correctAnswers
                                .sorted()
                                .joinToString(", ") {
                                    (it + 1).toString()
                                }

                        ExamFeedbackCard(
                            isCorrect = uiState.isCorrect,
                            message =
                                "Točni odgovori: $correctNumbers"
                        )

                        DailyQuestionCompletedCard()
                    }

                    uiState.errorMessage?.let { message ->

                        Text(
                            text = message,
                            color = Color(0xFFDC2626),
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DailyQuestionTitle(
    onBackClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(onClick = onBackClick) {

            Icon(
                imageVector =
                    Icons.AutoMirrored.Filled.ArrowBack,

                contentDescription = "Povratak",
                tint = AdvicePrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Pitanje dana",
                color = AdvicePrimary,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Malo učenja svaki dan",
                color = AdviceSecondaryText,
                fontSize = 13.sp
            )
        }

        Icon(
            imageVector = Icons.Default.CalendarToday,
            contentDescription = null,
            tint = AdvicePrimary,
            modifier = Modifier.size(25.dp)
        )
    }
}

@Composable
private fun DailyQuestionHeader(
    uiState: DailyQuestionUiState
) {

    val formattedDate = remember(uiState.date) {

        runCatching {

            LocalDate.parse(uiState.date).format(
                DateTimeFormatter.ofPattern(
                    "d. MMMM yyyy.",
                    Locale.forLanguageTag("hr-HR")
                )
            )

        }.getOrDefault(uiState.date)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = AdvicePrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = null,
                    tint = AdviceYellow,
                    modifier = Modifier.size(25.dp)
                )

                Text(
                    text = "DNEVNI IZAZOV",
                    color = AdviceYellow,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }

            Text(
                text = if (uiState.isAnswered)
                    "Današnji izazov završen!"
                else
                    "Provjeri svoje znanje!",

                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = if (uiState.isAnswered)
                    "Vrati se sutra po novo pitanje."
                else
                    "Svaki dan jedno novo pitanje za bolju pripremu ispita.",

                color = Color(0xFFCBD5E1),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            HorizontalDivider(
                color = Color(0xFF304763)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector = if (uiState.isAnswered)
                        Icons.Default.CheckCircle
                    else
                        Icons.Default.CalendarToday,

                    contentDescription = null,
                    tint = AdviceYellow,
                    modifier = Modifier.size(18.dp)
                )

                Text(
                    text = formattedDate,
                    color = AdviceYellow,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}