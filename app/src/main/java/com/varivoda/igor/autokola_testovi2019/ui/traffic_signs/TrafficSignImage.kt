package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText

@Composable
fun TrafficSignImage(
    imageResource: String,
    modifier: Modifier = Modifier,
    fallbackColor: Color = AdviceSecondaryText
) {
    AsyncImage(
        model = "file:///android_asset/traffic_signs/$imageResource",
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.Fit,
        placeholder = rememberVectorPainter(
            image = Icons.Default.Image
        ),
        error = rememberVectorPainter(
            image = Icons.Default.BrokenImage
        )
    )
}