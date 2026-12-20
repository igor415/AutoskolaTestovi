package com.varivoda.igor.autokola_testovi2019.ui.advice

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceText

@Composable
fun AdviceItemCard(
    tip: DrivingTip,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit
) {

    var expanded by rememberSaveable {
        mutableStateOf(false)
    }

    val categoryColor = when (tip.category) {
        TipCategory.PREPARATION -> Color(0xFF9333EA)
        TipCategory.TRAFFIC_RULES -> Color(0xFF2563EB)
        TipCategory.DRIVING -> Color(0xFF16803D)
        TipCategory.COMMON_MISTAKES -> Color(0xFFDC2626)
        TipCategory.EXAM_DAY -> Color(0xFFD97706)
    }

    val categoryIcon: ImageVector = when (tip.category) {
        TipCategory.PREPARATION -> Icons.Outlined.School
        TipCategory.TRAFFIC_RULES -> Icons.Outlined.MenuBook
        TipCategory.DRIVING -> Icons.Outlined.DirectionsCar
        TipCategory.COMMON_MISTAKES -> Icons.Outlined.Warning
        TipCategory.EXAM_DAY -> Icons.Outlined.Event
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .clickable {
                    expanded = !expanded
                }
                .padding(14.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(
                            categoryColor.copy(alpha = 0.1f),
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = categoryIcon,
                        contentDescription = null,
                        tint = categoryColor
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = tip.category.title,
                        fontSize = 12.sp,
                        color = categoryColor
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = tip.title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = AdviceText
                    )
                }

                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier.size(36.dp)
                ) {

                    Icon(
                        imageVector = if (isFavorite)
                            Icons.Filled.Bookmark
                        else
                            Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isFavorite)
                            "Ukloni iz spremljenih"
                        else
                            "Spremi savjet",
                        tint = if (isFavorite)
                            Color(0xFFCA8A04)
                        else
                            AdviceSecondaryText
                    )
                }

                Icon(
                    imageVector = if (expanded)
                        Icons.Filled.KeyboardArrowUp
                    else
                        Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (expanded)
                        "Zatvori savjet"
                    else
                        "Otvori savjet",
                    tint = AdviceSecondaryText
                )
            }

            AnimatedVisibility(visible = expanded) {

                Text(
                    text = tip.description,
                    modifier = Modifier.padding(top = 14.dp),
                    fontSize = 14.sp,
                    lineHeight = 22.sp,
                    color = AdviceSecondaryText
                )
            }
        }
    }
}