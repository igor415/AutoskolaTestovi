package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignImage
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsLoading
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsMessage

@Composable
internal fun TrafficSignsQuizBottomBar(
    enabled: Boolean,
    isLastQuestion: Boolean,
    onNextClick: () -> Unit
) {

    Surface(
        color = Color.White,
        shadowElevation = 4.dp
    ) {

        Button(
            onClick = onNextClick,
            enabled = enabled,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AdviceYellow,
                contentColor = AdvicePrimary
            )
        ) {

            Text(
                text = if (isLastQuestion)
                    "Prikaži rezultat"
                else
                    "Sljedeće pitanje",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}