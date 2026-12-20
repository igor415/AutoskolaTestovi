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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.ui.shared.*

@Composable
fun ExamResultScreen(
    uiState: TestUiState,
    onCloseClick: () -> Unit
) {

    val resultColor = if (uiState.isPassed) {
        ExamGreen
    } else {
        ExamRed
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        ExamTitle(
            title = "Rezultat ispita",
            onCloseClick = onCloseClick
        )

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
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .clip(CircleShape)
                        .background(
                            if (uiState.isPassed)
                                Color(0xFFFEF3C7)
                            else
                                ExamRedLight
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = if (uiState.isPassed)
                            Icons.Default.EmojiEvents
                        else
                            Icons.Default.Cancel,

                        contentDescription = null,

                        tint = if (uiState.isPassed)
                            Color(0xFFD97706)
                        else
                            ExamRed,

                        modifier = Modifier.size(48.dp)
                    )
                }

                Text(
                    text = if (uiState.isPassed)
                        "Ispit je položen!"
                    else
                        "Ispit nije položen",

                    color = resultColor,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = if (uiState.isPassed)
                        "Čestitamo! Odlično si savladao prometne propise."
                    else
                        "Nastavi vježbati i pokušaj ponovno.",

                    color = AdviceSecondaryText,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Center
                )

                Box(
                    modifier = Modifier.size(170.dp),
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        progress = {
                            (uiState.percentage / 100f)
                                .coerceIn(0f, 1f)
                        },
                        modifier = Modifier.fillMaxSize(),
                        color = resultColor,
                        trackColor = ExamBorder,
                        strokeWidth = 12.dp,
                        strokeCap = StrokeCap.Round
                    )

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "${uiState.percentage}%",
                            color = AdvicePrimary,
                            fontSize = 38.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "${uiState.correctCount}" +
                                    " / ${uiState.totalQuestions}",
                            color = AdviceSecondaryText,
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ExamResultMetric(
                modifier = Modifier.weight(1f),
                value = uiState.correctCount,
                title = "Točnih odgovora",
                icon = Icons.Default.CheckCircle,
                color = ExamGreen
            )

            ExamResultMetric(
                modifier = Modifier.weight(1f),
                value = uiState.incorrectCount,
                title = "Netočnih odgovora",
                icon = Icons.Default.Cancel,
                color = ExamRed
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = if (uiState.crossroadFailed)
                ExamRedLight
            else
                ExamGreenLight
        ) {

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Icon(
                    imageVector = if (uiState.crossroadFailed)
                        Icons.Default.Warning
                    else
                        Icons.Default.CheckCircle,

                    contentDescription = null,

                    tint = if (uiState.crossroadFailed)
                        ExamRed
                    else
                        ExamGreen
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {

                    Text(
                        text = "Raskrižja",
                        fontWeight = FontWeight.Bold,
                        color = AdvicePrimary,
                        fontSize = 16.sp
                    )

                    Text(
                        text = if (uiState.crossroadFailed)
                            "Ispit nije položen zbog pogrešnog odgovora na raskrižju."
                        else
                            "Sva raskrižja točno su riješena.",

                        color = if (uiState.crossroadFailed)
                            ExamRed
                        else
                            ExamGreen,

                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ExamResultMetric(
    modifier: Modifier = Modifier,
    value: Int,
    title: String,
    icon: ImageVector,
    color: Color
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(28.dp)
            )

            Text(
                text = value.toString(),
                color = color,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = title,
                color = AdviceSecondaryText,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}