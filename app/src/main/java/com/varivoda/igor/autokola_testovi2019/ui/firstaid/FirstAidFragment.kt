package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.varivoda.igor.autokola_testovi2019.R

class FirstAidFragment : Fragment() {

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

                MaterialTheme {

                    FirstAidScreen(
                        onBackClick = {
                            findNavController().popBackStack()
                        },
                        onQuestionsClick = {
                            navigateTo(
                                R.id.firstAidQuestionsFragment
                            )
                        },
                        onProceduresClick = {
                            navigateTo(
                                R.id.firstAidProceduresFragment
                            )
                        },
                        onQuizClick = {
                            navigateTo(
                                R.id.firstAidQuizFragment
                            )
                        },
                        onTipsClick = {
                            navigateTo(
                                R.id.firstAidTipsFragment
                            )
                        }
                    )
                }
            }
        }
    }

    private fun navigateTo(destinationId: Int) {

        val navController = findNavController()

        if (
            navController.currentDestination?.id ==
            R.id.firstAidFragment
        ) {

            navController.navigate(destinationId)
        }
    }
}