package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSign
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsData
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsLoading
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsMessage
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsViewModel
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsViewModelFactory
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TrafficSignsFavoritesFragment : Fragment() {

    private val viewModel by activityViewModels<TrafficSignsViewModel> {

        TrafficSignsViewModelFactory(
            ServiceLocator.providePreferences(
                requireContext().applicationContext
            )
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return ComposeView(requireContext()).apply {

            setViewCompositionStrategy(
                ViewCompositionStrategy
                    .DisposeOnViewTreeLifecycleDestroyed
            )

            setContent {

                val context = LocalContext.current

                val favoriteIds by viewModel.favoriteIds
                    .collectAsStateWithLifecycle()

                var loadingError by remember {
                    mutableStateOf(false)
                }

                val catalog by produceState<List<TrafficSign>?>(
                    initialValue = null
                ) {

                    try {

                        value = withContext(Dispatchers.IO) {
                            TrafficSignsData.load(
                                context.applicationContext
                            )
                        }

                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        loadingError = true
                    }
                }

                MaterialTheme {

                    val signs = catalog

                    when {

                        loadingError -> {

                            TrafficSignsMessage(
                                message = "Nije moguće učitati prometne znakove.",
                                onBackClick = {
                                    findNavController().popBackStack()
                                }
                            )
                        }

                        signs == null -> {
                            TrafficSignsLoading()
                        }

                        else -> {

                            TrafficSignsFavoritesScreen(
                                signs = signs,
                                favoriteIds = favoriteIds,

                                onFavoriteClick =
                                    viewModel::toggleFavorite,

                                onBackClick = {
                                    findNavController().popBackStack()
                                },

                                onSignClick = { sign ->

                                    val nav = findNavController()

                                    if (nav.currentDestination?.id ==
                                        com.varivoda.igor.autokola_testovi2019.R.id.trafficSignsFavoritesFragment
                                    ) {

                                        nav.navigate(
                                            com.varivoda.igor.autokola_testovi2019.R.id.trafficSignDetailsFragment,
                                            bundleOf(
                                                "signCode" to sign.code
                                            )
                                        )
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}