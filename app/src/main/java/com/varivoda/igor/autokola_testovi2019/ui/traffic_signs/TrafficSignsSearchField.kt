package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceText

@Composable
fun TrafficSignsSearchField(
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit
) {

    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChanged,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {

            Text(
                text = "Pronađi prometni znak...",
                color = AdviceSecondaryText,
                fontSize = 14.sp
            )
        },
        leadingIcon = {

            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = AdviceSecondaryText
            )
        },
        trailingIcon = {

            if (searchQuery.isNotEmpty()) {

                IconButton(
                    onClick = {
                        onSearchQueryChanged("")
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Obriši pretragu",
                        tint = AdviceSecondaryText
                    )
                }
            }
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = AdvicePrimary,
            unfocusedBorderColor = SignsBorder,
            focusedTextColor = AdviceText,
            unfocusedTextColor = AdviceText,
            cursorColor = AdvicePrimary
        )
    )
}