package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TrafficSignCategoryFragment : Fragment() {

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

        val categoryPrefix = requireArguments()
            .getString("categoryPrefix").orEmpty()

        val category = TrafficSignCategory.entries
            .firstOrNull {
                it.prefix == categoryPrefix
            }

        return ComposeView(requireContext()).apply {

            setViewCompositionStrategy(
                ViewCompositionStrategy
                    .DisposeOnViewTreeLifecycleDestroyed
            )

            setContent {

                val context = LocalContext.current

                val favoriteIds by viewModel.favoriteIds
                    .collectAsStateWithLifecycle()

                val catalog by produceState<List<TrafficSign>?>(
                    initialValue = null
                ) {

                    value = withContext(Dispatchers.IO) {
                        TrafficSignsData.load(
                            context.applicationContext
                        )
                    }
                }

                MaterialTheme {

                    val signs = catalog

                    when {

                        category == null -> {
                            TrafficSignsMessage(
                                message = "Kategorija nije pronađena.",
                                onBackClick = {
                                    findNavController().popBackStack()
                                }
                            )
                        }

                        signs == null -> {
                            TrafficSignsLoading()
                        }

                        else -> {

                            TrafficSignCategoryScreen(
                                category = category,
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
                                        R.id.trafficSignCategoryFragment
                                    ) {

                                        nav.navigate(
                                            R.id.trafficSignDetailsFragment,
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