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
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceYellow
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSign

@Composable
fun TrafficSignDetailsScreen(
    sign: TrafficSign,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        bottomBar = {

            Surface(
                color = Color.White,
                shadowElevation = 4.dp
            ) {

                Button(
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(54.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFavorite)
                            AdvicePrimary
                        else
                            AdviceYellow,

                        contentColor = if (isFavorite)
                            Color.White
                        else
                            AdvicePrimary
                    )
                ) {

                    Icon(
                        imageVector = if (isFavorite)
                            Icons.Default.Bookmark
                        else
                            Icons.Default.BookmarkBorder,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(10.dp))

                    Text(
                        text = if (isFavorite)
                            "Ukloni iz favorita"
                        else
                            "Dodaj u favorite",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {

                TrafficSignDetailsTitle(
                    isFavorite = isFavorite,
                    onFavoriteClick = onFavoriteClick,
                    onBackClick = onBackClick
                )
            }

            item {

                TrafficSignDetailsImageCard(sign)
            }

            if (sign.meaning.isNotBlank()) {

                item {

                    TrafficSignInformationCard(
                        title = "Značenje znaka",
                        description = sign.meaning,
                        icon = Icons.Default.Info,
                        iconColor = Color(0xFF2563EB),
                        iconBackground = Color(0xFFDBEAFE)
                    )
                }
            }

            if (sign.placement.isNotBlank()) {

                item {

                    TrafficSignInformationCard(
                        title = "Mjesto postavljanja",
                        description = sign.placement,
                        icon = Icons.Default.LocationOn,
                        iconColor = Color(0xFFD97706),
                        iconBackground = Color(0xFFFEF3C7)
                    )
                }
            }

            if (sign.variants.isNotEmpty()) {

                item {

                    TrafficSignVariantsCard(
                        variants = sign.variants
                    )
                }
            }
        }
    }
}