package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Signpost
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

@Composable
fun TrafficSignsTitle(
    onFavoritesClick: () -> Unit,
    onBack: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = null,
            tint = AdvicePrimary,
            modifier = Modifier.size(28.dp).clickable{
                onBack()
            }
        )

        Spacer(Modifier.width(10.dp))

        Text(
            text = "Prometni znakovi",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = AdvicePrimary,
            modifier = Modifier.weight(1f)
        )

        IconButton(
            onClick = onFavoritesClick
        ) {

            Icon(
                imageVector = Icons.Default.BookmarkBorder,
                contentDescription = "Spremljeni znakovi",
                tint = AdvicePrimary
            )
        }
    }
}