package com.varivoda.igor.autokola_testovi2019.ui.crossroads

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator

class CrossroadsFragment : Fragment() {

    private val viewModel: CrossroadsViewModel by viewModels {

        CrossroadsViewModelFactory(
            mainRepository =
                ServiceLocator.provideMainRepository(
                    requireContext()
                ),

            statisticsRepository =
                ServiceLocator.provideStatisticsRepository(
                    requireContext()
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

                val uiState by viewModel.uiState
                    .collectAsStateWithLifecycle()

                MaterialTheme {

                    CrossroadsScreen(
                        uiState = uiState,

                        onBackClick = {
                            findNavController().popBackStack()
                        },

                        onAllCrossroadsClick = {
                            val navController = findNavController()

                            if (
                                navController.currentDestination?.id ==
                                R.id.crossroadsFragment
                            ) {
                                navController.navigate(
                                    R.id.crossroadsListFragment
                                )
                            }
                        },

                        onStartPracticeClick = {

                            navigateToPractice(
                                CrossroadsPracticeMode.ALL
                            )
                        },

                        onQuickQuizClick = {

                            navigateToPractice(
                                CrossroadsPracticeMode.QUICK_QUIZ
                            )
                        },

                        onMistakesClick = {

                            navigateToPractice(
                                CrossroadsPracticeMode.MISTAKES
                            )
                        },

                        onRulesClick = {

                            val navController = findNavController()

                            if (
                                navController.currentDestination?.id ==
                                R.id.crossroadsFragment
                            ) {

                                navController.navigate(
                                    R.id.crossroadsRulesFragment
                                )
                            }
                        },

                        onRetryClick = {
                            viewModel.loadQuestions()
                        }
                    )
                }
            }
        }


    }

    private fun navigateToPractice(
        mode: CrossroadsPracticeMode
    ) {

        val navController = findNavController()

        if (
            navController.currentDestination?.id !=
            R.id.crossroadsFragment
        ) return

        navController.navigate(
            R.id.crossroadsPracticeFragment,

            CrossroadsPracticeFragment.createArguments(
                mode = mode
            )
        )
    }
}