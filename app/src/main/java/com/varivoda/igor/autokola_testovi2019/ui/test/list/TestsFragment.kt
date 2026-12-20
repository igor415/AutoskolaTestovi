package com.varivoda.igor.autokola_testovi2019.ui.test.list

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class TestsFragment : Fragment() {

    private val viewModel by viewModels<TestsViewModel> {

        val context = requireContext().applicationContext

        TestsViewModelFactory(
            mainRepository = ServiceLocator
                .provideMainRepository(context),

            statisticsRepository = ServiceLocator
                .provideStatisticsRepository(context)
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

                    TestsScreen(
                        uiState = uiState,

                        onTestClick = { testId ->
                            navigateToTest(testId)
                        },

                        onBackClick = {
                            findNavController().popBackStack()
                        }
                    )
                }
            }
        }
    }

    private fun navigateToTest(testId: Int) {

        val navController = findNavController()

        if (navController.currentDestination?.id ==
            R.id.testsFragment
        ) {

            navController.navigate(
                TestsFragmentDirections
                    .actionTestsFragmentToTestFragment(testId)
            )
        }
    }
}