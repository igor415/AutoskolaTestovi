package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary

@Composable
fun TrafficSignsLoading() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AdviceBackground),
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator(
            color = AdvicePrimary
        )
    }
}

@Composable
fun TrafficSignsMessage(
    message: String,
    onBackClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AdviceBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = message,
            color = AdvicePrimary,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onBackClick
        ) {
            Text("Natrag")
        }
    }
}