package com.varivoda.igor.autokola_testovi2019.ui.test

import android.animation.LayoutTransition
import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.addCallback
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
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
import com.google.android.gms.common.ConnectionResult
import com.varivoda.igor.autokola_testovi2019.App
import com.varivoda.igor.autokola_testovi2019.data.AppDatabase
import com.varivoda.igor.autokola_testovi2019.data.repo.LearningRecorder
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.data.model.FinishImage
import com.varivoda.igor.autokola_testovi2019.data.pref.Preferences
import com.varivoda.igor.autokola_testovi2019.databinding.FragmentTestBinding
import com.varivoda.igor.autokola_testovi2019.di.ServiceLocator
import com.varivoda.igor.autokola_testovi2019.ui.shared.vibratePhone
import com.varivoda.igor.autokola_testovi2019.ui.test.util.CancelExamPopup
import com.varivoda.igor.autokola_testovi2019.ui.test.util.MediaPlayerHelper
import java.lang.Exception


class TestFragment : Fragment() {

    private val viewModel by viewModels<TestViewModel> {

        val app = requireContext().applicationContext as App

        TestViewModelFactory(
            mainRepository = app.mainRepository,
            statisticsRepository = ServiceLocator
                .provideStatisticsRepository(app)
        )
    }

    private var cancelExamPopup: AlertDialog? = null
    private var isTimerCalled = false

    private var mInterstitialAd: InterstitialAd? = null
    private var isAdLoading = false

    private lateinit var mediaPlayerHelper: MediaPlayerHelper
    private lateinit var preferences: Preferences

    private val shownAdQuestions = mutableSetOf<Int>()

    private var lastFeedbackQuestionId: Int? = null
    private var countdownPlayed = false

    private var adLoadGeneration = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        preferences =
            (requireContext().applicationContext as App).preferences

        val testId = TestFragmentArgs
            .fromBundle(requireArguments())
            .testId

        return ComposeView(requireContext()).apply {

            setViewCompositionStrategy(
                ViewCompositionStrategy
                    .DisposeOnViewTreeLifecycleDestroyed
            )

            setContent {

                MaterialTheme {

                    TestScreenRoute(
                        testId = testId,
                        viewModel = viewModel,
                        onCloseClick = {
                            requestCloseExam()
                        }
                    )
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
                    if (allowed) loadInterstitial() else {
                        adLoadGeneration++
                        isAdLoading = false
                        mInterstitialAd = null
                    }
                }
            }
        }

        savedInstanceState?.let { state ->

            shownAdQuestions.addAll(
                state.getIntegerArrayList("shown_ad_questions")
                    .orEmpty()
            )

            lastFeedbackQuestionId =
                state.getInt("last_feedback_question", -1)
                    .takeIf { it != -1 }

            countdownPlayed =
                state.getBoolean("countdown_played")
        }

        mediaPlayerHelper = MediaPlayerHelper(
            viewLifecycleOwner.lifecycle,
            requireContext()
        )

        val testId = TestFragmentArgs
            .fromBundle(requireArguments())
            .testId

        observeElapsedTime()
        observeCurrentQuestion()
        observeQuestionResult()
        observeCloseTest()

        requireActivity()
            .onBackPressedDispatcher
            .addCallback(viewLifecycleOwner) {

                requestCloseExam()
            }

        viewModel.getQuestionListForTestId(testId)

        loadInterstitial()
    }

    private fun requestCloseExam() {

        if (
            viewModel.showFinishState.value == true ||
            viewModel.currentTime.value == null
        ) {

            findNavController().popBackStack()
            return
        }

        if (viewModel.currentTime.value == 0L) {

            showCancelExamPopup(isTimeExpired = true)
            return
        }

        showCancelExamPopup(isTimeExpired = false)
    }

    private fun showCancelExamPopup(
        isTimeExpired: Boolean
    ) {

        cancelExamPopup?.dismiss()

        cancelExamPopup = CancelExamPopup.getPopup(
            fragmentActivity = requireActivity(),
            context = requireContext(),
            isTimeExpired = isTimeExpired,
            onConfirm = {
                findNavController().popBackStack()
            }
        )

        if (isTimeExpired) {
            cancelExamPopup?.setCancelable(false)
        }

        cancelExamPopup?.show()
    }

    private fun observeCloseTest() {

        viewModel.closeTest.observe(viewLifecycleOwner) {

            if (it != true) return@observe

            viewModel.clearCloseTest()

            findNavController().popBackStack()
        }
    }

    private fun observeQuestionResult() {

        viewModel.questionResult.observe(viewLifecycleOwner) { result ->

            if (
                result == null ||
                viewModel.rightAnswerShowing.value != true
            ) return@observe

            val questionId = viewModel.currentQuestion.value
                ?.first
                ?.databaseId
                ?: return@observe

            if (lastFeedbackQuestionId == questionId) {
                return@observe
            }

            lastFeedbackQuestionId = questionId

            if (result.first.isEmpty()) {

                if (!preferences.getSoundSwitch()) {
                    mediaPlayerHelper.correct.start()
                }

            } else {

                vibratePhone(500)
            }
        }
    }

    private fun observeCurrentQuestion() {

        viewModel.currentQuestion.observe(viewLifecycleOwner) { item ->

            val question = item?.first ?: return@observe

            if (viewModel.currentTime.value == null) {
                return@observe
            }

            if (
                question.ordinalNumber in listOf(8, 24, 33) &&
                shownAdQuestions.add(question.ordinalNumber)
            ) {

                showInterstitial()
            }
        }
    }

    private fun observeElapsedTime() {

        viewModel.currentTimeString.observe(viewLifecycleOwner) { time ->

            if (time == null) return@observe

            if (time == "00:00" && !isTimerCalled) {

                isTimerCalled = true

                showCancelExamPopup(
                    isTimeExpired = true
                )
            }

            if (
                time == "00:03" &&
                !countdownPlayed &&
                !preferences.getSoundSwitch()
            ) {

                countdownPlayed = true

                mediaPlayerHelper.countdown.start()
            }
        }
    }

    private fun showInterstitial() {
        if (!AdConsent.canRequestAds.value) return

        val ad = mInterstitialAd

        if (ad == null) {

            loadInterstitial()
            return
        }

        mInterstitialAd = null

        ad.fullScreenContentCallback =
            object : FullScreenContentCallback() {

                override fun onAdDismissedFullScreenContent() {

                    if (isAdded && view != null) {
                        loadInterstitial()
                    }
                }

                override fun onAdFailedToShowFullScreenContent(
                    adError: AdError
                ) {

                    if (isAdded && view != null) {
                        loadInterstitial()
                    }
                }
            }

        ad.show(requireActivity())
    }

    private fun loadInterstitial() {
        if (!AdConsent.canRequestAds.value) return

        if (
            isAdLoading ||
            mInterstitialAd != null ||
            !isAdded ||
            view == null
        ) return

        isAdLoading = true

        val generation = ++adLoadGeneration

        try {

            InterstitialAd.load(
                requireContext(),

                getString(R.string.interstitial_ad),

                AdRequest.Builder().build(),

                object : InterstitialAdLoadCallback() {

                    override fun onAdFailedToLoad(
                        adError: LoadAdError
                    ) {

                        if (generation != adLoadGeneration) return

                        isAdLoading = false
                        mInterstitialAd = null
                    }

                    override fun onAdLoaded(
                        interstitialAd: InterstitialAd
                    ) {

                        if (generation != adLoadGeneration) return

                        isAdLoading = false

                        if (isAdded && view != null) {
                            mInterstitialAd = interstitialAd
                        }
                    }
                }
            )

        } catch (e: Exception) {

            isAdLoading = false
            mInterstitialAd = null
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {

        outState.putIntegerArrayList(
            "shown_ad_questions",
            ArrayList(shownAdQuestions)
        )

        outState.putInt(
            "last_feedback_question",
            lastFeedbackQuestionId ?: -1
        )

        outState.putBoolean(
            "countdown_played",
            countdownPlayed
        )

        super.onSaveInstanceState(outState)
    }

    override fun onResume() {

        super.onResume()

        viewModel.resumeLearning()
    }

    override fun onPause() {

        viewModel.pauseLearning()

        super.onPause()
    }

    override fun onDestroyView() {

        cancelExamPopup?.dismiss()
        cancelExamPopup = null

        mInterstitialAd = null
        isAdLoading = false
        isTimerCalled = false

        adLoadGeneration++

        super.onDestroyView()
    }
}