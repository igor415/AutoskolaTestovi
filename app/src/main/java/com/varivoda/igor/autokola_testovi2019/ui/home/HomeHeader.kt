package com.varivoda.igor.autokola_testovi2019.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText

@Composable
fun HomeTitle(color: androidx.compose.ui.graphics.Color = HomePrimary) {
    Text(
        text = "Autoškola",
        fontSize = 30.sp,
        fontWeight = FontWeight.ExtraBold,
        color = color
    )
}

@Composable
fun HomeHeader(
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            HomeTitle()

            Text(
                text = "Tvoj put do vozačke dozvole",
                fontSize = 14.sp,
                color = HomeSecondary
            )
        }


    }
}