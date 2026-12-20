package com.varivoda.igor.autokola_testovi2019.ui.test.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow

@Composable
fun TestListCard(
    test: TestListItem,
    onClick: () -> Unit
) {

    val hasAttempts = test.attempts > 0

    val resultColor = if (test.isPassed) {
        Color(0xFF16A34A)
    } else {
        Color(0xFFD97706)
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFFE8EFF8)),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = test.testId
                            .toString()
                            .padStart(2, '0'),
                        color = AdvicePrimary,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {

                    Text(
                        text = "Test ${test.testId}",
                        color = AdvicePrimary,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${test.questionCount} pitanja · 45 min",
                        color = AdviceSecondaryText,
                        fontSize = 13.sp
                    )
                }

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(AdviceYellow),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Pokreni test",
                        tint = AdvicePrimary,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            if (hasAttempts) {

                HorizontalDivider(
                    color = Color(0xFFE2E8F0)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Najbolji rezultat",
                        color = AdviceSecondaryText,
                        fontSize = 13.sp,
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        text = "${test.bestPercentage}%",
                        color = resultColor,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                LinearProgressIndicator(
                    progress = {
                        (test.bestPercentage / 100f)
                            .coerceIn(0f, 1f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = resultColor,
                    trackColor = Color(0xFFE2E8F0),
                    gapSize = 0.dp,
                    drawStopIndicator = {}
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Broj pokušaja: ${test.attempts}",
                        color = AdviceSecondaryText,
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f)
                    )

                    Icon(
                        imageVector = if (test.isPassed)
                            Icons.Default.CheckCircle
                        else
                            Icons.Default.Cancel,
                        contentDescription = null,
                        tint = resultColor,
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(Modifier.width(5.dp))

                    Text(
                        text = if (test.isPassed)
                            "Položen"
                        else
                            "Nije položen",
                        color = resultColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

            } else {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = Color(0xFF94A3B8),
                        modifier = Modifier.size(15.dp)
                    )

                    Text(
                        text = "Još nije započet",
                        color = Color(0xFF94A3B8),
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}