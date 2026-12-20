package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CrossroadsStatisticsRow(
    uiState: CrossroadsUiState
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        CrossroadsStatCard(
            modifier = Modifier.weight(1f),
            value = uiState.totalQuestions,
            title = "Ukupno",
            icon = Icons.Outlined.Layers,
            color = CrossroadsPrimary
        )

        CrossroadsStatCard(
            modifier = Modifier.weight(1f),
            value = uiState.masteredQuestions,
            title = "Savladano",
            icon = Icons.Outlined.CheckCircle,
            color = CrossroadsGreen
        )

        CrossroadsStatCard(
            modifier = Modifier.weight(1f),
            value = uiState.wrongQuestions,
            title = "Pogreške",
            icon = Icons.Outlined.ErrorOutline,
            color = CrossroadsRed
        )
    }
}

@Composable
private fun CrossroadsStatCard(
    modifier: Modifier = Modifier,
    value: Int,
    title: String,
    icon: ImageVector,
    color: Color
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(23.dp)
            )

            Text(
                text = value.toString(),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )

            Text(
                text = title,
                fontSize = 12.sp,
                color = CrossroadsSecondary
            )
        }
    }
}