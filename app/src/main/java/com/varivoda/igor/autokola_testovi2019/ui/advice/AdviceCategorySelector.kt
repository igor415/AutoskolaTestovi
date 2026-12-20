package com.varivoda.igor.autokola_testovi2019.ui.advice

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText

@Composable
fun AdviceCategorySelector(
    selectedCategory: TipCategory?,
    onCategorySelected: (TipCategory?) -> Unit
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        item {
            AdviceCategoryChip(
                title = "Svi",
                selected = selectedCategory == null,
                onClick = {
                    onCategorySelected(null)
                }
            )
        }

        items(TipCategory.entries.toList()) { category ->

            AdviceCategoryChip(
                title = category.title,
                selected = selectedCategory == category,
                onClick = {
                    onCategorySelected(category)
                }
            )
        }
    }
}

@Composable
fun AdviceCategoryChip(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = if (selected)
            AdvicePrimary
        else
            Color.White
    ) {

        Text(
            text = title,
            modifier = Modifier.padding(
                horizontal = 18.dp,
                vertical = 10.dp
            ),
            color = if (selected)
                Color.White
            else
                AdviceSecondaryText,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        )
    }
}