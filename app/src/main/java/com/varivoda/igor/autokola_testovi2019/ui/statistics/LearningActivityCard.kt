package com.varivoda.igor.autokola_testovi2019.ui.statistics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText

@Composable
fun LearningActivityCard(
    uiState: StatisticsUiState
) {

    var selectedPeriod by rememberSaveable {
        mutableStateOf(7)
    }

    val values = if (selectedPeriod == 7) {
        uiState.activity7Days
    } else {
        uiState.activity30Days
    }

    val labels = if (selectedPeriod == 7) {
        uiState.activity7Labels
    } else {
        uiState.activity30Labels
    }

    StatisticsCard {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF1F5F9))
                .padding(4.dp),

            horizontalArrangement =
                Arrangement.spacedBy(4.dp)
        ) {

            PeriodSelector(
                title = "7 dana",
                selected = selectedPeriod == 7,
                modifier = Modifier.weight(1f),
                onClick = {
                    selectedPeriod = 7
                }
            )

            PeriodSelector(
                title = "30 dana",
                selected = selectedPeriod == 30,
                modifier = Modifier.weight(1f),
                onClick = {
                    selectedPeriod = 30
                }
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            text = values.sum().toString(),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AdvicePrimary
        )

        Text(
            text = "Odgovorenih pitanja",
            fontSize = 13.sp,
            color = AdviceSecondaryText
        )

        Spacer(Modifier.height(20.dp))

        ActivityBarChart(
            values = values,
            labels = labels
        )
    }
}