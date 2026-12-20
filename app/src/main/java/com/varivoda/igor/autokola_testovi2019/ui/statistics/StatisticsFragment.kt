package com.varivoda.igor.autokola_testovi2019.ui.statistics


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
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator

class StatisticsFragment : Fragment() {

    private lateinit var viewModel: StatisticsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository =
            ServiceLocator.provideStatisticsRepository(
                requireContext()
            )

        viewModel = ViewModelProvider(
            this,
            StatisticsViewModelFactory(repository)
        )[StatisticsViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = ComposeView(requireContext()).apply {

        setViewCompositionStrategy(
            ViewCompositionStrategy
                .DisposeOnViewTreeLifecycleDestroyed
        )

        setContent {

            val uiState by viewModel.uiState.collectAsState()

            MaterialTheme {

                StatisticsScreen(
                    {findNavController().popBackStack()},
                    uiState = uiState,

                    onPracticeWrongQuestions = {
                        findNavController().navigate(
                            R.id.mistakesFragment
                        )
                    },

                    onTestClick = { testId ->
                        // Navigaciju ćemo dodati kasnije
                    },

                    onResetStatistics = {
                        viewModel.resetStatistics()
                    }
                )
            }
        }
    }
}