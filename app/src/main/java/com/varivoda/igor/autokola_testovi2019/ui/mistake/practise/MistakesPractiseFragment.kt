package com.varivoda.igor.autokola_testovi2019.ui.mistake.practise

import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator


import android.app.AlertDialog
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
import com.varivoda.igor.autokola_testovi2019.ui.test.util.CancelExamPopup

// Dodaj import za ServiceLocator

class MistakesPracticeFragment : Fragment() {

    private var exitDialog: AlertDialog? = null

    private val viewModel by viewModels<MistakesPracticeViewModel> {

        MistakesPracticeViewModelFactory(
            repository = ServiceLocator
                .provideStatisticsRepository(
                    requireContext().applicationContext
                )
        )
    }

    override fun onDestroyView() {
        exitDialog?.dismiss()
        exitDialog = null
        super.onDestroyView()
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

                    MistakesPracticeScreen(
                        uiState = uiState,
                        onAnswerSelected =
                            viewModel::onAnswerSelected,
                        onConfirmClick =
                            viewModel::confirmAnswer,
                        onNextClick =
                            viewModel::nextQuestion,
                        onRetryClick =
                            viewModel::loadQuestions,
                        onCloseClick = {
                            findNavController().popBackStack()
                        },
                        onRequestExitConfirmation = {
                            if (exitDialog?.isShowing != true) {
                                exitDialog = CancelExamPopup.getPopup(
                                    requireActivity(), requireContext(),
                                    isTimeExpired = false, isPractice = true
                                ) {
                                    findNavController().popBackStack()
                                }.also { it.show() }
                            }
                        }
                    )
                }
            }
        }
    }
}