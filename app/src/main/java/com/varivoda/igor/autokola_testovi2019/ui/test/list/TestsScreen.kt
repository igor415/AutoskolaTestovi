package com.varivoda.igor.autokola_testovi2019.ui.test.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText

@Composable
fun TestsScreen(
    uiState: TestsUiState,
    onTestClick: (Int) -> Unit = {},
    onBackClick: () -> Unit = {}
) {

    Scaffold(
        containerColor = AdviceBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        when {

            uiState.isLoading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color = AdvicePrimary
                    )
                }
            }

            uiState.errorMessage != null -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = uiState.errorMessage,
                        color = AdviceSecondaryText
                    )
                }
            }

            else -> {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    item(key = "title") {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {


                            Column {

                                Text(
                                    text = "Ispitni testovi",
                                    color = AdvicePrimary,
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Pripremi se za polaganje ispita",
                                    color = AdviceSecondaryText,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }

                    item(key = "header") {

                        TestsHeaderCard(
                            uiState = uiState
                        )
                    }

                    item(key = "section_title") {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Odaberi test",
                                color = AdvicePrimary,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )

                            Text(
                                text = "${uiState.totalTests} testova",
                                color = AdviceSecondaryText,
                                fontSize = 13.sp
                            )
                        }
                    }

                    items(
                        items = uiState.tests,
                        key = { it.testId }
                    ) { test ->

                        TestListCard(
                            test = test,
                            onClick = {
                                onTestClick(test.testId)
                            }
                        )
                    }
                }
            }
        }
    }
}