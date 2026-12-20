package com.varivoda.igor.autokola_testovi2019.ui.firstaid.quiz


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun FirstAidQuizResult(
    uiState: FirstAidQuizUiState,
    onRestartClick: () -> Unit,
    onBackClick: () -> Unit
) {

    val resultColor = when {

        uiState.percentage >= 80 -> QuizGreen

        uiState.percentage >= 50 -> Color(0xFFD97706)

        else -> QuizRed
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(
                        Color(0xFFFEF3C7),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.EmojiEvents,
                    contentDescription = null,
                    tint = Color(0xFFD97706),
                    modifier = Modifier.size(40.dp)
                )
            }

            Text(
                text = "Kviz je završen!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = QuizPrimary
            )

            Text(
                text = when {

                    uiState.percentage == 100 ->
                        "Izvrstan rezultat!"

                    uiState.percentage >= 80 ->
                        "Odlično znanje prve pomoći."

                    uiState.percentage >= 50 ->
                        "Dobar rezultat, nastavi vježbati."

                    else ->
                        "Ponovi gradivo i pokušaj ponovno."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = QuizSecondary,
                textAlign = TextAlign.Center
            )

            Box(
                modifier = Modifier.size(160.dp),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator(
                    progress = {
                        uiState.percentage / 100f
                    },
                    modifier = Modifier.fillMaxSize(),
                    color = resultColor,
                    trackColor = Color(0xFFE2E8F0),
                    strokeWidth = 12.dp
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "${uiState.percentage}%",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = QuizPrimary
                    )

                    Text(
                        text = "uspješnost",
                        style = MaterialTheme.typography.bodySmall,
                        color = QuizSecondary
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                QuizResultStat(
                    modifier = Modifier.weight(1f),
                    value = uiState.correctCount,
                    title = "Točnih",
                    color = QuizGreen
                )

                QuizResultStat(
                    modifier = Modifier.weight(1f),
                    value = uiState.incorrectCount,
                    title = "Netočnih",
                    color = QuizRed
                )
            }
        }
    }

    Button(
        onClick = onRestartClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 54.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = QuizYellow,
            contentColor = QuizPrimary
        )
    ) {

        Icon(
            imageVector = Icons.Outlined.Refresh,
            contentDescription = null
        )

        Spacer(Modifier.width(8.dp))

        Text(
            text = "Novi kviz",
            fontWeight = FontWeight.Bold
        )
    }

    TextButton(
        onClick = onBackClick,
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = "Povratak na prvu pomoć",
            color = QuizPrimary
        )
    }
}

@Composable
private fun QuizResultStat(
    modifier: Modifier,
    value: Int,
    title: String,
    color: Color
) {

    Column(
        modifier = modifier
            .background(
                color = color.copy(alpha = 0.08f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        Text(
            text = value.toString(),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = color
        )

        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = color
        )
    }
}