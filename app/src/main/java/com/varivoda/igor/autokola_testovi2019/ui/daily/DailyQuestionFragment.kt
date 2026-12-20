package com.varivoda.igor.autokola_testovi2019.ui.daily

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
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import java.time.LocalDate
import kotlin.getValue

class DailyQuestionFragment : Fragment() {

    private val viewModel by viewModels<DailyQuestionViewModel> {

        val context = requireContext().applicationContext

        DailyQuestionViewModelFactory(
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

                val uiState by viewModel.uiState
                    .collectAsStateWithLifecycle()

                MaterialTheme {

                    DailyQuestionScreen(
                        uiState = uiState,

                        onAnswerSelected =
                            viewModel::onAnswerSelected,

                        onConfirmClick =
                            viewModel::confirmAnswer,

                        onRetryClick =
                            viewModel::loadDailyQuestion,

                        onBackClick = {
                            findNavController().popBackStack()
                        }
                    )
                }
            }
        }
    }

    override fun onResume() {

        super.onResume()

        val state = viewModel.uiState.value

        if (state.date != LocalDate.now().toString()) {

            viewModel.loadDailyQuestion()
        }
    }
}