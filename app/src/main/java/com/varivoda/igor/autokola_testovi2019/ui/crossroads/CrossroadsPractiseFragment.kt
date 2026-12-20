package com.varivoda.igor.autokola_testovi2019.ui.crossroads


import android.app.AlertDialog
import android.os.Bundle
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.stringResource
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
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import com.varivoda.igor.autokola_testovi2019.ui.test.util.CancelExamPopup

class CrossroadsPracticeFragment : Fragment() {

    private var exitDialog: AlertDialog? = null

    override fun onDestroyView() {

        adLoadGeneration++

        interstitialAd?.fullScreenContentCallback = null
        interstitialAd = null

        isAdLoading = false
        isAdShowing = false


        exitDialog?.dismiss()
        exitDialog = null
        super.onDestroyView()
    }

    companion object {

        const val ARG_MODE = "practiceMode"
        const val ARG_QUESTION_ID = "questionId"

        fun createArguments(
            mode: CrossroadsPracticeMode,
            questionId: Int? = null
        ): Bundle {

            return Bundle().apply {

                putString(ARG_MODE, mode.name)

                questionId?.let {
                    putInt(ARG_QUESTION_ID, it)
                }
            }
        }
    }

    private var interstitialAd: InterstitialAd? = null

    private var isAdLoading = false

    private var isAdShowing = false

    private var lastAdShownAt: Long? = null

    private var answeredQuestionsSinceAd = 0

    private var adLoadGeneration = 0

    private val minimumAdInterval = 120_000L

    private val interstitialAdUnitId: String
        get() = getString(R.string.interstitial_ad)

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

                override fun onAdShowedFullScreenContent() {

                    lastAdShownAt = SystemClock.elapsedRealtime()

                    answeredQuestionsSinceAd = 0
                }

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



    private val viewModel: CrossroadsPracticeViewModel
            by viewModels {

                val modeName = arguments?.getString(ARG_MODE)

                val mode = CrossroadsPracticeMode.entries
                    .firstOrNull { it.name == modeName }
                    ?: CrossroadsPracticeMode.ALL

                val questionId = arguments
                    ?.getInt(ARG_QUESTION_ID, -1)
                    ?.takeIf { it != -1 }

                CrossroadsPracticeViewModelFactory(
                    mainRepository =
                        ServiceLocator.provideMainRepository(
                            requireContext()
                        ),

                    statisticsRepository =
                        ServiceLocator.provideStatisticsRepository(
                            requireContext()
                        ),

                    mode = mode,
                    questionId = questionId
                )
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

                    CrossroadsPracticeScreen(
                        uiState = uiState,

                        onAnswerSelected =
                            viewModel::onAnswerSelected,

                        onConfirmClick =
                            viewModel::confirmAnswer,

                        onNextClick =
                            ::handleNextQuestion,

                        onRepeatMistakesClick =
                            viewModel::repeatMistakes,

                        onRestartClick =
                            viewModel::restartPractice,

                        onRetryClick =
                            viewModel::loadQuestions,

                        onBackClick = {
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

    private fun handleNextQuestion() {

        val state = viewModel.uiState.value

        if (
            !state.isAnswerConfirmed ||
            state.isSaving ||
            state.isFinished ||
            isAdShowing
        ) return

        answeredQuestionsSinceAd++

        val now = SystemClock.elapsedRealtime()

        val enoughTimePassed = lastAdShownAt?.let {
            now - it >= minimumAdInterval
        } ?: true

        val shouldShowAd = when (state.mode) {

            CrossroadsPracticeMode.ALL -> {

                !state.isLastQuestion &&
                        answeredQuestionsSinceAd >= 10
            }

            CrossroadsPracticeMode.QUICK_QUIZ -> {

                state.isLastQuestion &&
                        answeredQuestionsSinceAd >= 10
            }

            CrossroadsPracticeMode.MISTAKES -> {

                !state.isLastQuestion &&
                        answeredQuestionsSinceAd >= 10
            }

            CrossroadsPracticeMode.SINGLE -> false
        }

        if (
            shouldShowAd &&
            enoughTimePassed &&
            interstitialAd != null
        ) {

            showInterstitialAd {

                viewModel.nextQuestion()
            }

        } else {

            viewModel.nextQuestion()

            loadInterstitialAd()
        }
    }
}