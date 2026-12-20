package com.varivoda.igor.autokola_testovi2019.ui.mistake

import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R

// Dodaj import za ServiceLocator

class MistakesFragment : Fragment() {

    private val viewModel by viewModels<MistakesViewModel> {

        MistakesViewModelFactory(
            repository = ServiceLocator
                .provideStatisticsRepository(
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

                val uiState by viewModel.uiState.collectAsState()

                MaterialTheme {

                    MistakesScreen(
                        onBackClick = {
                            findNavController().popBackStack()
                        },
                        uiState = uiState,
                        onPracticeClick = {
                            findNavController().navigate(
                                R.id.mistakesPracticeFragment
                            )
                        }
                    )
                }
            }
        }
    }
}