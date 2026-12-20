package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignImage

@Composable
fun TrafficSignVariantsCard(
    variants: List<String>
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Varijante znaka",
                color = AdvicePrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Dodatne izvedbe prometnog znaka.",
                color = AdviceSecondaryText,
                fontSize = 13.sp
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                items(variants.distinct()) { imageResource ->

                    Box(
                        modifier = Modifier
                            .size(112.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF8FAFC))
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        TrafficSignImage(
                            imageResource = imageResource,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}