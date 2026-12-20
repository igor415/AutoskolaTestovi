package com.varivoda.igor.autokola_testovi2019.ui.firstaid

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.varivoda.igor.autokola_testovi2019.ui.advice.NativeAdItem

private val QuestionsBackground = Color(0xFFF4F6F9)
private val QuestionsPrimary = Color(0xFF0C2345)
private val QuestionsSecondary = Color(0xFF64748B)
private val QuestionsYellow = Color(0xFFFDE047)
private val QuestionsGreen = Color(0xFF16A34A)

@Composable
fun FirstAidQuestionsScreen(
    questions: List<FirstAidQuestion>,
    onBackClick: () -> Unit
) {

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var expandedIds by rememberSaveable {
        mutableStateOf(arrayListOf<Int>())
    }

    val filteredQuestions = remember(
        questions,
        searchQuery
    ) {

        val query = searchQuery.trim()

        if (query.isBlank()) {
            questions
        } else {
            questions.filter { question ->

                question.question.contains(
                    query,
                    ignoreCase = true
                ) ||
                        question.answer.contains(
                            query,
                            ignoreCase = true
                        ) ||
                        question.category.title.contains(
                            query,
                            ignoreCase = true
                        )
            }
        }
    }

    val allExpanded = filteredQuestions.isNotEmpty() &&
            filteredQuestions.all { it.id in expandedIds }

    Scaffold(
        containerColor = QuestionsBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                FirstAidQuestionsTitle(
                    onBackClick = onBackClick
                )
            }

            item {
                FirstAidQuestionsHeader()
            }

            item {
                FirstAidSearchField(
                    searchQuery = searchQuery,
                    onSearchQueryChanged = {
                        searchQuery = it
                    }
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = if (searchQuery.isBlank()) {
                            "Ukupno pitanja: ${questions.size}"
                        } else {
                            "Pronađeno: ${filteredQuestions.size}"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = QuestionsSecondary,
                        modifier = Modifier.weight(1f)
                    )

                    if (filteredQuestions.isNotEmpty()) {

                        TextButton(
                            onClick = {

                                expandedIds = if (allExpanded) {

                                    ArrayList(
                                        expandedIds.filterNot { id ->
                                            filteredQuestions.any {
                                                it.id == id
                                            }
                                        }
                                    )

                                } else {

                                    ArrayList(
                                        (
                                                expandedIds +
                                                        filteredQuestions.map { it.id }
                                                ).distinct()
                                    )
                                }
                            }
                        ) {

                            Text(
                                text = if (allExpanded) {
                                    "Zatvori sve"
                                } else {
                                    "Otvori sve"
                                },
                                color = QuestionsPrimary
                            )
                        }
                    }
                }
            }

            if (filteredQuestions.isEmpty()) {

                item {
                    FirstAidQuestionsEmptyState(
                        onClearSearch = {
                            searchQuery = ""
                        }
                    )
                }

            } else {

                filteredQuestions.forEachIndexed { index, question ->
                    item(key = "question_${question.id}") {

                    FirstAidQuestionCard(
                        question = question,
                        isExpanded = question.id in expandedIds,
                        onClick = {

                            expandedIds = if (
                                question.id in expandedIds
                            ) {

                                ArrayList(
                                    expandedIds.filterNot {
                                        it == question.id
                                    }
                                )

                            } else {

                                ArrayList(
                                    expandedIds + question.id
                                )
                            }
                        }
                    )
                    }
                    if (index == 9 || index == 44) {
                        item(key = "ad_after_${index + 1}") {
                            NativeAdItem()
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FirstAidQuestionsTitle(
    onBackClick: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(onClick = onBackClick) {

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Natrag",
                tint = QuestionsPrimary
            )
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Ispitna pitanja",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = QuestionsPrimary
            )

            Text(
                text = "Pripremi se za usmeni ispit",
                style = MaterialTheme.typography.bodyMedium,
                color = QuestionsSecondary
            )
        }
    }
}

@Composable
private fun FirstAidQuestionsHeader() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = QuestionsPrimary
        )
    ) {

        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.MenuBook,
                    contentDescription = null,
                    tint = QuestionsYellow,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                Text(
                    text = "Uči svojim tempom",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Pokušaj samostalno odgovoriti prije otvaranja odgovora.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFCBD5E1)
                )
            }
        }
    }
}

@Composable
private fun FirstAidSearchField(
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit
) {

    OutlinedTextField(
        value = searchQuery,
        onValueChange = onSearchQueryChanged,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        placeholder = {

            Text(
                text = "Pretraži pitanja...",
                color = QuestionsSecondary
            )
        },
        leadingIcon = {

            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = null,
                tint = QuestionsSecondary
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
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "Obriši pretragu",
                        tint = QuestionsSecondary
                    )
                }
            }
        },
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = QuestionsPrimary,
            unfocusedBorderColor = Color(0xFFE2E8F0),
            focusedTextColor = QuestionsPrimary,
            unfocusedTextColor = QuestionsPrimary,
            cursorColor = QuestionsPrimary
        )
    )
}

@Composable
private fun FirstAidQuestionCard(
    question: FirstAidQuestion,
    isExpanded: Boolean,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column {

            Surface(
                onClick = onClick,
                color = Color.White
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .background(
                                color = Color(0xFFE8EFF8),
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = question.id.toString(),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = QuestionsPrimary
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {

                        Text(
                            text = question.category.title,
                            style = MaterialTheme.typography.labelSmall,
                            color = QuestionsSecondary
                        )

                        Text(
                            text = question.question,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = QuestionsPrimary
                        )
                    }

                    Icon(
                        imageVector = if (isExpanded) {
                            Icons.Outlined.ExpandLess
                        } else {
                            Icons.Outlined.ExpandMore
                        },
                        contentDescription = if (isExpanded) {
                            "Sakrij odgovor"
                        } else {
                            "Prikaži odgovor"
                        },
                        tint = QuestionsSecondary
                    )
                }
            }

            AnimatedVisibility(
                visible = isExpanded
            ) {

                Column(
                    modifier = Modifier.padding(
                        start = 14.dp,
                        end = 14.dp,
                        bottom = 14.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    HorizontalDivider(
                        color = Color(0xFFE2E8F0)
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(0xFFF0FDF4),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = QuestionsGreen,
                                modifier = Modifier.size(20.dp)
                            )

                            Text(
                                text = "Odgovor",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF166534)
                            )
                        }

                        Text(
                            text = question.answer,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF334155)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FirstAidQuestionsEmptyState(
    onClearSearch: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = Color(0xFFE8EFF8),
                        shape = RoundedCornerShape(32.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Outlined.SearchOff,
                    contentDescription = null,
                    tint = QuestionsSecondary,
                    modifier = Modifier.size(32.dp)
                )
            }

            Text(
                text = "Nema pronađenih pitanja",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = QuestionsPrimary
            )

            Text(
                text = "Pokušaj s drugim pojmom za pretraživanje.",
                style = MaterialTheme.typography.bodyMedium,
                color = QuestionsSecondary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            TextButton(
                onClick = onClearSearch
            ) {

                Text(
                    text = "Obriši pretragu",
                    color = QuestionsPrimary
                )
            }
        }
    }
}