package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

@Composable
fun TrafficSignsEmptyState(
    onClearSearch: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Box(
            modifier = Modifier
                .size(76.dp)
                .clip(RoundedCornerShape(50))
                .background(Color(0xFFE8EFF8)),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Default.SearchOff,
                contentDescription = null,
                tint = AdvicePrimary,
                modifier = Modifier.size(38.dp)
            )
        }

        Text(
            text = "Nema rezultata",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = AdvicePrimary
        )

        Text(
            text = "Pokušaj pretražiti znak prema " +
                    "nazivu ili njegovoj oznaci.",
            fontSize = 14.sp,
            color = AdviceSecondaryText,
            textAlign = TextAlign.Center
        )

        TextButton(
            onClick = onClearSearch
        ) {

            Text(
                text = "Obriši pretragu",
                color = AdvicePrimary
            )
        }
    }
}