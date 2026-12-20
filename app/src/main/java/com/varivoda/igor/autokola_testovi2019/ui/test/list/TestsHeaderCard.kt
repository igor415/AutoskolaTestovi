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
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow

@Composable
fun TestsHeaderCard(
    uiState: TestsUiState
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = AdvicePrimary
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = "TVOJA PRIPREMA",
                color = AdviceYellow,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Text(
                text = "Spreman za ispit?",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Vježbaj prometne propise kroz " +
                        "${uiState.totalTests} ispitnih testova.",
                color = Color(0xFFCBD5E1),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                TestsHeaderMetric(
                    modifier = Modifier.weight(1f),
                    value = uiState.totalTests.toString(),
                    title = "Testova"
                )

                TestsHeaderMetric(
                    modifier = Modifier.weight(1f),
                    value = uiState.totalQuestions.toString(),
                    title = "Pitanja"
                )

                TestsHeaderMetric(
                    modifier = Modifier.weight(1f),
                    value = "45 min",
                    title = "Po testu"
                )
            }

            HorizontalDivider(
                color = Color(0xFF304763)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color(0xFF86EFAC),
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    text = "Položeni testovi: " +
                            "${uiState.passedTests}/${uiState.totalTests}",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun TestsHeaderMetric(
    modifier: Modifier = Modifier,
    value: String,
    title: String
) {

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF203858))
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {

        Text(
            text = value,
            color = AdviceYellow,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = title,
            color = Color(0xFFCBD5E1),
            fontSize = 12.sp
        )
    }
}