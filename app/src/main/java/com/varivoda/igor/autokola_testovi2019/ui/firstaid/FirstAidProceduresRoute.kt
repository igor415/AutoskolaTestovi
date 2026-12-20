package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal fun FirstAidProceduresRoute(
    onBackClick: () -> Unit,
    content: @Composable (List<FirstAidProcedure>) -> Unit
) {

    val context = LocalContext.current.applicationContext

    var procedures by remember {
        mutableStateOf<List<FirstAidProcedure>?>(null)
    }

    var hasError by remember {
        mutableStateOf(false)
    }

    var retryCount by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(retryCount) {

        hasError = false

        try {

            procedures = withContext(Dispatchers.IO) {
                FirstAidData.getProcedures(context)
            }

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            hasError = true
        }
    }

    val loadedProcedures = procedures

    when {

        hasError -> {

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

                    Text("Nije moguće učitati postupke.")

                    Button(
                        onClick = { retryCount++ }
                    ) {
                        Text("Pokušaj ponovno")
                    }

                    TextButton(onClick = onBackClick) {
                        Text("Natrag")
                    }
                }
            }
        }

        loadedProcedures == null -> {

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
            content(loadedProcedures)
        }
    }
}