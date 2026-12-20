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
fun TrafficSignCard(
    sign: TrafficSign,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onClick: () -> Unit = {}
) {

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFFF1F5F9))
                        .padding(
                            horizontal = 8.dp,
                            vertical = 4.dp
                        )
                ) {

                    Text(
                        text = sign.code,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AdviceSecondaryText
                    )
                }

                Spacer(Modifier.weight(1f))

                IconButton(
                    onClick = onFavoriteClick
                ) {

                    Icon(
                        imageVector = if (isFavorite) {
                            Icons.Default.Bookmark
                        } else {
                            Icons.Default.BookmarkBorder
                        },
                        contentDescription = if (isFavorite) {
                            "Ukloni iz favorita"
                        } else {
                            "Spremi u favorite"
                        },
                        tint = if (isFavorite) {
                            Color(0xFFD97706)
                        } else {
                            AdviceSecondaryText
                        }
                    )
                }
            }

            TrafficSignImage(
                imageResource = sign.imageResource,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(8.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = sign.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = AdvicePrimary,
                textAlign = TextAlign.Center,
                minLines = 3
            )

            Spacer(Modifier.height(4.dp))
        }
    }
}