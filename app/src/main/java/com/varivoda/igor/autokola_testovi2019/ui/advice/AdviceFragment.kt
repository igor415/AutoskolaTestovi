package com.varivoda.igor.autokola_testovi2019.ui.advice

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceBackground
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdvicePrimary
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceSecondaryText
import com.varivoda.igor.autokola_testovi2019.ui.shared.AdviceText
import com.varivoda.igor.autokola_testovi2019.ui.shared.ScreenTopBar
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit



class AdviceFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            MaterialTheme {
                AdviceScreen({findNavController().popBackStack()})
            }
        }
    }
}

@Composable
fun AdviceScreen(onBackClick: () -> Unit) {

    val context = LocalContext.current

    val preferences = ServiceLocator.preferences

    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }
    var selectedCategory by rememberSaveable {
        mutableStateOf<TipCategory?>(null)
    }

    var showFavorites by rememberSaveable {
        mutableStateOf(false)
    }

    var favoriteIds by remember {
        mutableStateOf(
            preferences?.getFavoriteTips().orEmpty()
        )
    }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    fun toggleFavorite(tipId: Int) {
        favoriteIds = if (tipId in favoriteIds) {
            favoriteIds - tipId
        } else {
            favoriteIds + tipId
        }

        preferences?.setFavoriteTips(favoriteIds)
    }

    val tips = DrivingTipsData.tips

    val filteredTips = tips.filter { tip ->

        val categoryMatches =
            selectedCategory == null ||
                    tip.category == selectedCategory

        val favoriteMatches =
            !showFavorites || tip.id in favoriteIds

        val searchMatches =
            tip.title.contains(searchQuery, ignoreCase = true)

        categoryMatches && favoriteMatches && searchMatches
    }

    val dailyTip = remember(tips) {
        val day = TimeUnit.MILLISECONDS.toDays(
            System.currentTimeMillis()
        )

        tips[(day % tips.size).toInt()]
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        containerColor = AdviceBackground,
//        bottomBar = {
//            AdviceBannerAd()
//        }
    ) { paddingValues ->

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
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
                        text = "Savjeti za polaganje",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = AdvicePrimary,
                        modifier = Modifier.weight(1f)
                    )

                    IconButton(
                        onClick = {
                            showFavorites = !showFavorites
                            selectedCategory = null
                        }
                    ) {
                        Icon(
                            imageVector = if (showFavorites)
                                Icons.Filled.Bookmark
                            else
                                Icons.Outlined.BookmarkBorder,
                            contentDescription = "Spremljeni savjeti",
                            tint = AdvicePrimary
                        )
                    }
                }
            }

            item {
                AdviceHeaderCard()
            }

            item {
                DailyTipCard(dailyTip)
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth()
                        .onFocusChanged { focusState ->
                            if (focusState.isFocused) {
                                scope.launch {
                                    //listState.animateScrollToItem(3)
                                }
                            }
                        },
                    placeholder = {
                        Text("Pretraži savjete...")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Pretraži"
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { searchQuery = "" }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Obriši"
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = AdvicePrimary,
                        unfocusedBorderColor = Color(0xFFE2E8F0)
                    )
                )
            }

            item {
                AdviceCategorySelector(
                    selectedCategory = selectedCategory,
                    onCategorySelected = {
                        selectedCategory = it
                        showFavorites = false
                    }
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = if (showFavorites)
                            "Spremljeni savjeti"
                        else
                            "Korisni savjeti",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = AdviceText,
                        modifier = Modifier.weight(1f)
                    )

                    Text(
                        text = "${filteredTips.size} savjeta",
                        fontSize = 13.sp,
                        color = AdviceSecondaryText
                    )
                }
            }

//            items(
//                items = filteredTips,
//                key = { it.id }
//            ) { tip ->
//
//                AdviceItemCard(
//                    tip = tip,
//                    isFavorite = tip.id in favoriteIds,
//                    onFavoriteClick = {
//                        toggleFavorite(tip.id)
//                    }
//                )
//            }
            itemsIndexed(
                items = filteredTips,
                key = { _, tip -> tip.id }
            ) { index, tip ->

                AdviceItemCard(
                    tip = tip,
                    isFavorite = tip.id in favoriteIds,
                    onFavoriteClick = {
                        toggleFavorite(tip.id)
                    }
                )

                if ((index + 1) in listOf(11, 30) &&
                    index < filteredTips.lastIndex &&
                    searchQuery.isBlank() &&
                    !showFavorites
                ) {
                    Spacer(modifier = Modifier.height(14.dp))

                    NativeAdItem()

                }
            }

            if (filteredTips.isEmpty()) {
                item {
                    Text(
                        text = when {
                            searchQuery.isNotBlank() ->
                                "Nema rezultata pretraživanja."

                            showFavorites ->
                                "Još nemaš spremljenih savjeta."

                            else ->
                                "Nema dostupnih savjeta."
                        },
                        color = AdviceSecondaryText,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }


}

