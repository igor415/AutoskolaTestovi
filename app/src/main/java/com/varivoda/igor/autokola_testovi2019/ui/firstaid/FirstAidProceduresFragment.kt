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

class FirstAidProceduresFragment : Fragment() {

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

                    FirstAidProceduresRoute(
                        onBackClick = {
                            findNavController().popBackStack()
                        }
                    ) { procedures ->

                        FirstAidProceduresScreen(
                            procedures = procedures,
                            onBackClick = {
                                findNavController().popBackStack()
                            },
                            onProcedureClick = { procedureId ->

                                val navController =
                                    findNavController()

                                if (
                                    navController.currentDestination?.id ==
                                    R.id.firstAidProceduresFragment
                                ) {

                                    navController.navigate(
                                        R.id.firstAidProcedureDetailsFragment,
                                        FirstAidProcedureDetailsFragment
                                            .createArguments(procedureId)
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}