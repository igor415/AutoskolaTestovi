package com.varivoda.igor.autokola_testovi2019.ui.crossroads.rules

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
import com.varivoda.igor.autokola_testovi2019.ui.crossroads.CrossroadsPracticeFragment
import com.varivoda.igor.autokola_testovi2019.ui.crossroads.CrossroadsPracticeMode

class CrossroadsRulesFragment : Fragment() {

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

                    CrossroadsRulesScreen(
                        onBackClick = {
                            findNavController().popBackStack()
                        },
                        onPracticeClick = {

                            val navController = findNavController()

                            if (
                                navController.currentDestination?.id ==
                                R.id.crossroadsRulesFragment
                            ) {

                                navController.navigate(
                                    R.id.crossroadsPracticeFragment,
                                    CrossroadsPracticeFragment
                                        .createArguments(
                                            mode = CrossroadsPracticeMode.ALL
                                        )
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}