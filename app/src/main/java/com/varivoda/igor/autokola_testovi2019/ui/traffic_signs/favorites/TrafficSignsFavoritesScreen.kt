package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSign
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignCard

@Composable
fun TrafficSignsFavoritesScreen(
    signs: List<TrafficSign>,
    favoriteIds: Set<String>,
    onFavoriteClick: (String) -> Unit = {},
    onSignClick: (TrafficSign) -> Unit = {},
    onBackClick: () -> Unit = {}
) {

    val favoriteSigns = remember(signs, favoriteIds) {
        signs.filter { it.code in favoriteIds }
    }

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item(
                key = "title",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(onClick = onBackClick) {

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Natrag",
                            tint = AdvicePrimary
                        )
                    }

                    Text(
                        text = "Omiljeni znakovi",
                        color = AdvicePrimary,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item(
                key = "header",
                span = { GridItemSpan(maxLineSpan) }
            ) {

                TrafficSignsFavoritesHeader(
                    count = favoriteSigns.size
                )
            }

            if (favoriteSigns.isEmpty()) {

                item(
                    key = "empty",
                    span = { GridItemSpan(maxLineSpan) }
                ) {

                    TrafficSignsFavoritesEmptyState(
                        onBackClick = onBackClick
                    )
                }

            } else {

                items(
                    items = favoriteSigns,
                    key = { it.code }
                ) { sign ->

                    TrafficSignCard(
                        sign = sign,
                        isFavorite = true,
                        onFavoriteClick = {
                            onFavoriteClick(sign.code)
                        },
                        onClick = {
                            onSignClick(sign)
                        }
                    )
                }
            }
        }
    }
}


    @Composable
    fun TrafficSignsFavoritesHeader(count: Int) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = AdvicePrimary
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                color = Color.White.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = AdviceYellow,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "TVOJA KOLEKCIJA",
                        color = AdviceYellow,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                Text(
                    text = "Omiljeni znakovi",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Brzo pristupi spremljenim znakovima " +
                            "i ponovi njihova značenja.",
                    color = Color(0xFFC4D1E2),
                    fontSize = 14.sp,
                    lineHeight = 21.sp
                )

                HorizontalDivider(
                    color = Color.White.copy(alpha = 0.15f)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = count.toString(),
                        color = AdviceYellow,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = when {
                            count % 100 in 11..14 -> "spremljenih znakova"
                            count % 10 == 1 -> "spremljeni znak"
                            count % 10 in 2..4 -> "spremljena znaka"
                            else -> "spremljenih znakova"
                        },
                        color = Color.White,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }


@Composable
private fun TrafficSignsFavoritesEmptyState(
    onBackClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE8EFF8)),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.BookmarkBorder,
                    contentDescription = null,
                    tint = AdvicePrimary,
                    modifier = Modifier.size(38.dp)
                )
            }

            Text(
                text = "Još nema omiljenih znakova",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AdvicePrimary,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Spremi prometne znakove koje želiš kasnije ponoviti.",
                color = AdviceSecondaryText,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                textAlign = TextAlign.Center
            )

            Button(
                onClick = onBackClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AdviceYellow,
                    contentColor = AdvicePrimary
                )
            ) {

                Text(
                    text = "Istraži prometne znakove",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}