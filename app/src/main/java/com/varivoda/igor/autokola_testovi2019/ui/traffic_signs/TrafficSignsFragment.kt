package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs

import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.core.view.doOnNextLayout
import androidx.core.view.isVisible
import androidx.core.view.setPadding
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.runtime.getValue
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator

class TrafficSignsFragment : Fragment() {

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

                val favoriteIds by viewModel.favoriteIds
                    .collectAsStateWithLifecycle()

                MaterialTheme {

                    TrafficSignsScreen(

                        favoriteIds = favoriteIds,

                        onFavoriteClick = viewModel::toggleFavorite,

                        onCategoryClick = { category ->

                            navigateTo(
                                R.id.trafficSignCategoryFragment,
                                bundleOf(
                                    "categoryPrefix" to category.prefix
                                )
                            )
                        },

                        onSignClick = { sign ->

                            navigateTo(
                                R.id.trafficSignDetailsFragment,
                                bundleOf(
                                    "signCode" to sign.code
                                )
                            )
                        },

                        onFavoritesClick = {
                            navigateTo(R.id.trafficSignsFavoritesFragment)

                        },
                        onBack = {
                            findNavController().popBackStack()
                        },

                        onQuizClick = {
                            navigateTo(R.id.trafficSignsQuizFragment)

                        }
                    )
                }
            }
        }
    }

    private fun navigateTo(
        destination: Int,
        arguments: Bundle? = null
    ) {

        val nav = findNavController()

        if (nav.currentDestination?.id == R.id.signsFragment) {
            nav.navigate(destination, arguments)
        }
    }
}