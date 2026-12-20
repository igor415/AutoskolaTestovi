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
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.details.TrafficSignDetailsScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TrafficSignDetailsFragment : Fragment() {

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

        val signCode = requireArguments()
            .getString("signCode").orEmpty()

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

                    if (signs == null) {

                        TrafficSignsLoading()

                    } else {

                        val sign = signs.firstOrNull {
                            it.code == signCode
                        }

                        if (sign == null) {

                            TrafficSignsMessage(
                                message = "Prometni znak nije pronađen.",
                                onBackClick = {
                                    findNavController().popBackStack()
                                }
                            )

                        } else {

                            TrafficSignDetailsScreen(
                                sign = sign,

                                isFavorite = sign.code in favoriteIds,

                                onFavoriteClick = {
                                    viewModel.toggleFavorite(sign.code)
                                },

                                onBackClick = {
                                    findNavController().popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}