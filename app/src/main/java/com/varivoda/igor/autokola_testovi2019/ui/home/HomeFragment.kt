package com.varivoda.igor.autokola_testovi2019.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator

class HomeFragment : Fragment() {

    private val viewModel by viewModels<HomeViewModel> {

        val context = requireContext().applicationContext

        HomeViewModelFactory(
            mainRepository =
                ServiceLocator.provideMainRepository(context),

            statisticsRepository =
                ServiceLocator.provideStatisticsRepository(context),

            preferences =
                ServiceLocator.providePreferences(context)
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

                    HomeScreen(
                        uiState = uiState,

                        onTestsClick = {
                            findNavController().navigate(R.id.testsFragment)
                        },

                        onTrafficSignsClick = {

                            findNavController().navigate(
                                R.id.signsFragment
                            )
                        },

                        onMistakesClick = {

                            findNavController().navigate(
                                R.id.mistakesFragment
                            )
                        },

                        onCrossroadsClick = {
                            findNavController().navigate(R.id.crossroadsFragment)
                        },

                        onStatisticsClick = {

                            findNavController().navigate(
                                R.id.statisticsFragment
                            )
                        },

                        onAdviceClick = {

                            findNavController().navigate(
                                R.id.adviceFragment
                            )
                        },


                        onDailyQuestionClick = { questionId ->
                            findNavController().navigate(R.id.dailyQuestionFragment)
                        },
                        onFirstAidClick = {
                            findNavController().navigate(R.id.firstAidFragment)
                        }
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadHomeData()
    }
}