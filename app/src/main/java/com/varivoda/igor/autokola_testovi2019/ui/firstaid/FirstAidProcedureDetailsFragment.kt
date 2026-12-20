package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class FirstAidProcedureDetailsFragment : Fragment() {

    companion object {

        private const val ARG_PROCEDURE_ID = "procedureId"

        fun createArguments(
            procedureId: Int
        ): Bundle {

            return Bundle().apply {
                putInt(ARG_PROCEDURE_ID, procedureId)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val procedureId = arguments?.getInt(
            ARG_PROCEDURE_ID,
            -1
        ) ?: -1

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

                        val procedure = procedures.find {
                            it.id == procedureId
                        }

                        if (procedure != null) {

                            FirstAidProcedureDetailsScreen(
                                procedure = procedure,
                                onBackClick = {
                                    findNavController().popBackStack()
                                }
                            )

                        } else {

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(24.dp),
                                horizontalAlignment =
                                    Alignment.CenterHorizontally,
                                verticalArrangement =
                                    Arrangement.Center
                            ) {

                                Text("Postupak nije pronađen.")

                                TextButton(
                                    onClick = {
                                        findNavController()
                                            .popBackStack()
                                    }
                                ) {
                                    Text("Natrag")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}