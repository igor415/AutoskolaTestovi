package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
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
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow

@Composable
internal fun TrafficSignsQuizResultScreen(
    uiState: TrafficSignsQuizUiState,
    onRestartClick: () -> Unit,
    onCloseClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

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
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFEF3C7)),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = Color(0xFFD97706),
                        modifier = Modifier.size(44.dp)
                    )
                }

                Text(
                    text = "Kviz završen!",
                    color = AdvicePrimary,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = when {

                        uiState.successPercentage == 100 ->
                            "Savršeno! Svi odgovori su točni."

                        uiState.successPercentage >= 80 ->
                            "Odlično poznaješ prometne znakove."

                        uiState.successPercentage >= 50 ->
                            "Dobar rezultat, nastavi vježbati."

                        else ->
                            "Još malo vježbe i bit ćeš sve bolji."
                    },
                    color = AdviceSecondaryText,
                    textAlign = TextAlign.Center
                )

                Box(
                    modifier = Modifier.size(150.dp),
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        progress = {
                            uiState.successPercentage / 100f
                        },
                        modifier = Modifier.fillMaxSize(),
                        color = Color(0xFF16A34A),
                        trackColor = Color(0xFFE2E8F0),
                        strokeWidth = 10.dp
                    )

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "${uiState.successPercentage}%",
                            color = AdvicePrimary,
                            fontSize = 34.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Uspješnost",
                            color = AdviceSecondaryText,
                            fontSize = 12.sp
                        )
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TrafficSignsQuizResultMetric(
                        modifier = Modifier.weight(1f),
                        count = uiState.correctCount,
                        title = "Točnih",
                        color = Color(0xFF16A34A),
                        background = Color(0xFFDCFCE7)
                    )

                    TrafficSignsQuizResultMetric(
                        modifier = Modifier.weight(1f),
                        count = uiState.incorrectCount,
                        title = "Netočnih",
                        color = Color(0xFFDC2626),
                        background = Color(0xFFFEE2E2)
                    )
                }
            }
        }

        Button(
            onClick = onRestartClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AdviceYellow,
                contentColor = AdvicePrimary
            )
        ) {

            Text(
                text = "Ponovi kviz",
                fontWeight = FontWeight.Bold
            )
        }

        OutlinedButton(
            onClick = onCloseClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = AdvicePrimary
            )
        ) {

            Text("Povratak na prometne znakove")
        }
    }
}