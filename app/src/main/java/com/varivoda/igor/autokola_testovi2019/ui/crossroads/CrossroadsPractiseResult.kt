package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.ExpandableQuestionImage

@Composable
internal fun CrossroadsPracticeResult(
    uiState: CrossroadsPracticeUiState,
    onRepeatMistakesClick: () -> Unit,
    onRestartClick: () -> Unit,
    onBackClick: () -> Unit
) {

    val percentage = uiState.percentage

    val resultColor = when {
        percentage >= 80 -> PracticeGreen
        percentage >= 50 -> Color(0xFFD97706)
        else -> PracticeRed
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

            verticalArrangement =
                Arrangement.spacedBy(18.dp)
        ) {

            Icon(
                imageVector = if (percentage >= 80) {
                    Icons.Outlined.EmojiEvents
                } else {
                    Icons.Outlined.School
                },

                contentDescription = null,
                tint = resultColor,
                modifier = Modifier.size(64.dp)
            )

            Text(
                text = when {
                    percentage == 100 -> "Savršen rezultat!"
                    percentage >= 80 -> "Odličan rezultat!"
                    percentage >= 50 -> "Dobar napredak!"
                    else -> "Nastavi vježbati!"
                },

                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PracticePrimary,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Završio si vježbanje raskrižja.",
                color = PracticeSecondary,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            Box(
                modifier = Modifier.size(170.dp),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator(
                    progress = { percentage / 100f },
                    modifier = Modifier.fillMaxSize(),
                    color = resultColor,
                    trackColor = Color(0xFFE2E8F0),
                    strokeWidth = 12.dp
                )

                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "$percentage%",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = PracticePrimary
                    )

                    Text(
                        text = "${uiState.correctCount} od " +
                                "${uiState.totalQuestions} točno",

                        fontSize = 13.sp,
                        color = PracticeSecondary
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                CrossroadsResultStat(
                    modifier = Modifier.weight(1f),
                    value = uiState.correctCount,
                    title = "Točno",
                    color = PracticeGreen,
                    background = Color(0xFFDCFCE7)
                )

                CrossroadsResultStat(
                    modifier = Modifier.weight(1f),
                    value = uiState.incorrectCount,
                    title = "Netočno",
                    color = PracticeRed,
                    background = Color(0xFFFEE2E2)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                Icon(
                    imageVector = Icons.Outlined.CheckCircle,
                    contentDescription = null,
                    tint = PracticeGreen,
                    modifier = Modifier.size(18.dp)
                )

                Text(
                    text = "Rezultati su spremljeni u statistiku",
                    fontSize = 12.sp,
                    color = PracticeSecondary
                )
            }
        }
    }

    if (uiState.wrongQuestionIds.isNotEmpty()) {

        Button(
            onClick = onRepeatMistakesClick,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp),

            shape = RoundedCornerShape(12.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = PracticeYellow,
                contentColor = PracticePrimary
            )
        ) {

            Icon(
                imageVector = Icons.Outlined.Refresh,
                contentDescription = null
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = "Ponovi pogreške " +
                        "(${uiState.wrongQuestionIds.size})",

                fontWeight = FontWeight.Bold
            )
        }
    }

    OutlinedButton(
        onClick = onRestartClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 50.dp),

        shape = RoundedCornerShape(12.dp),

        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = PracticePrimary
        )
    ) {

        Text(
            text = "Ponovno vježbaj",
            fontWeight = FontWeight.Bold
        )
    }

    TextButton(
        onClick = onBackClick,
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = "Povratak",
            color = PracticePrimary
        )
    }
}

@Composable
private fun CrossroadsResultStat(
    modifier: Modifier = Modifier,
    value: Int,
    title: String,
    color: Color,
    background: Color
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = background
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = value.toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )

            Text(
                text = title,
                fontSize = 13.sp,
                color = color
            )
        }
    }
}