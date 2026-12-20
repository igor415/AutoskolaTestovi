package com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.quiz

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import com.varivoda.igor.autokola_testovi2019.AdConsent
import androidx.navigation.fragment.findNavController
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsData
import com.varivoda.igor.autokola_testovi2019.ui.traffic_signs.TrafficSignsMessage
import com.varivoda.igor.autokola_testovi2019.ui.test.util.CancelExamPopup
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TrafficSignsQuizFragment : Fragment() {

    private val viewModel by viewModels<TrafficSignsQuizViewModel>()
    private var exitDialog: AlertDialog? = null
    private var interstitialAd: InterstitialAd? = null
    private var isAdLoading = false
    private var isAdShowing = false
    private var adLoadGeneration = 0

    private val interstitialAdUnitId
        get() = getString(R.string.interstitial_ad)

    override fun onDestroyView() {
        exitDialog?.dismiss()
        exitDialog = null

        adLoadGeneration++

        interstitialAd?.fullScreenContentCallback = null
        interstitialAd = null

        isAdLoading = false
        isAdShowing = false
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

                val context = LocalContext.current

                val uiState by viewModel.uiState
                    .collectAsStateWithLifecycle()

                var loadingError by remember {
                    mutableStateOf(false)
                }

                LaunchedEffect(Unit) {

                    if (!viewModel.uiState.value.isLoading) {
                        return@LaunchedEffect
                    }

                    try {

                        val signs = withContext(Dispatchers.IO) {
                            TrafficSignsData.load(
                                context.applicationContext
                            )
                        }

                        viewModel.startQuiz(signs)

                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        loadingError = true
                    }
                }

                MaterialTheme {

                    if (loadingError) {

                        TrafficSignsMessage(
                            message = "Nije moguće učitati prometne znakove.",
                            onBackClick = {
                                findNavController().popBackStack()
                            }
                        )

                    } else {

                        TrafficSignsQuizScreen(
                            uiState = uiState,

                            onAnswerClick = viewModel::selectAnswer,

                            onNextClick = ::handleNextQuestion,

                            onRestartClick = viewModel::restartQuiz,

                            onCloseClick = {
                                findNavController().popBackStack()
                            },
                            onRequestExitConfirmation = {
                                if (exitDialog?.isShowing != true) {
                                    exitDialog = CancelExamPopup.getPopup(
                                        requireActivity(), requireContext(),
                                        isTimeExpired = false, isQuiz = true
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

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                AdConsent.canRequestAds.collect { allowed ->
                    if (allowed) loadInterstitialAd() else {
                        adLoadGeneration++
                        isAdLoading = false
                        interstitialAd = null
                    }
                }
            }
        }

        loadInterstitialAd()
    }

    private fun loadInterstitialAd() {

        val context = context ?: return
        if (!AdConsent.canRequestAds.value) return

        if (
            isAdLoading ||
            isAdShowing ||
            interstitialAd != null
        ) return

        isAdLoading = true

        val generation = adLoadGeneration

        InterstitialAd.load(
            context,
            interstitialAdUnitId,
            AdRequest.Builder().build(),

            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {

                    if (generation != adLoadGeneration) return

                    interstitialAd = ad
                    isAdLoading = false
                }

                override fun onAdFailedToLoad(error: LoadAdError) {

                    if (generation != adLoadGeneration) return

                    interstitialAd = null
                    isAdLoading = false
                }
            }
        )
    }
    private fun showInterstitialAd(
        onFinished: () -> Unit
    ) {

        if (isAdShowing) return

        val ad = interstitialAd
        val currentActivity = activity

        if (
            !AdConsent.canRequestAds.value ||
            ad == null ||
            currentActivity == null ||
            currentActivity.isFinishing ||
            currentActivity.isDestroyed
        ) {
            onFinished()
            loadInterstitialAd()
            return
        }

        interstitialAd = null
        isAdShowing = true

        val generation = adLoadGeneration

        ad.fullScreenContentCallback =
            object : FullScreenContentCallback() {

                override fun onAdDismissedFullScreenContent() {
                    finishAd()
                }

                override fun onAdFailedToShowFullScreenContent(
                    error: AdError
                ) {
                    finishAd()
                }

                private fun finishAd() {

                    if (generation != adLoadGeneration) return

                    isAdShowing = false

                    onFinished()

                    loadInterstitialAd()
                }
            }

        ad.show(currentActivity)
    }

    private fun handleNextQuestion() {

        if (isAdShowing) return

        val state = viewModel.uiState.value

        if (state.isLastQuestion) {

            showInterstitialAd {
                viewModel.nextQuestion()
            }

        } else {

            viewModel.nextQuestion()
        }
    }
}