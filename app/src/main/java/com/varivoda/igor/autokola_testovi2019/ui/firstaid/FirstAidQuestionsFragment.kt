package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FirstAidQuestionsFragment : Fragment() {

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

                    FirstAidQuestionsRoute(
                        onBackClick = {
                            findNavController().popBackStack()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FirstAidQuestionsRoute(
    onBackClick: () -> Unit
) {

    val context = LocalContext.current.applicationContext

    var questions by remember {
        mutableStateOf<List<FirstAidQuestion>?>(null)
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    var retryCount by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(retryCount) {

        errorMessage = null

        try {

            questions = withContext(Dispatchers.IO) {
                FirstAidData.getQuestions(context)
            }

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            errorMessage = "Nije moguće učitati pitanja."
        }
    }

    val loadedQuestions = questions

    when {

        errorMessage != null -> {

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color(0xFFF4F6F9)
            ) {

                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(
                        12.dp,
                        Alignment.CenterVertically
                    )
                ) {

                    Text(
                        text = errorMessage.orEmpty()
                    )

                    Button(
                        onClick = {
                            retryCount++
                        }
                    ) {
                        Text("Pokušaj ponovno")
                    }

                    TextButton(
                        onClick = onBackClick
                    ) {
                        Text("Natrag")
                    }
                }
            }
        }

        loadedQuestions == null -> {

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color(0xFFF4F6F9)
            ) {

                Box(
                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color = Color(0xFF0C2345)
                    )
                }
            }
        }

        else -> {

            FirstAidQuestionsScreen(
                questions = loadedQuestions,
                onBackClick = onBackClick
            )
        }
    }
}