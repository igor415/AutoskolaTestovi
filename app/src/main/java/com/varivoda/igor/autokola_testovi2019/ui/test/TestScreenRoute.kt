package com.varivoda.igor.autokola_testovi2019.ui.test

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState

@Composable
fun TestScreenRoute(
    testId: Int,
    viewModel: TestViewModel,
    onCloseClick: () -> Unit
) {

    val currentQuestion by viewModel.currentQuestion
        .observeAsState()

    val currentTime by viewModel.currentTime
        .observeAsState()

    val currentTimeString by viewModel.currentTimeString
        .observeAsState()

    val checkboxState by viewModel.checkBoxState
        .observeAsState()

    val questionResult by viewModel.questionResult
        .observeAsState()

    val rightAnswerShowing by viewModel.rightAnswerShowing
        .observeAsState(false)

    val isLastQuestion by viewModel.isLastQuestion
        .observeAsState(false)

    val showFinishState by viewModel.showFinishState
        .observeAsState(false)

    val question = currentQuestion?.first

    val choices = question?.choices
        ?.split("#")
        .orEmpty()

    val selectedAnswers = buildSet {

        if (checkboxState?.firstChecked == true) {
            add(0)
        }

        if (checkboxState?.secondChecked == true) {
            add(1)
        }

        if (checkboxState?.thirdChecked == true) {
            add(2)
        }
    }

    val correctAnswers = question?.correctAnswer
        ?.split(",")
        ?.mapIndexedNotNull { index, value ->

            index.takeIf {
                value.trim() == "1"
            }
        }
        ?.toSet()
        .orEmpty()

    val uiState = TestUiState(

        testId = testId,

        totalQuestions = viewModel.questionList.size
            .takeIf { it > 0 } ?: 38,

        currentQuestionNumber =
            question?.ordinalNumber ?: 1,

        questionText =
            question?.questionText.orEmpty(),

        imageResource =
            question?.imageResource.orEmpty(),

        choices = choices,

        selectedAnswers = selectedAnswers,

        correctAnswers = correctAnswers,

        remainingTime = currentTimeString ?: "45:00",

        remainingSeconds = currentTime ?: 2700L,

        correctCount =
            questionResult?.second ?: 0,

        incorrectCount =
            viewModel.incorrectAnswersCount,

        isLoading = question == null,

        isStarted = currentTime != null,

        isAnswerConfirmed =
            rightAnswerShowing == true && currentTime != null,

        isLastQuestion = isLastQuestion == true,

        isFinished = showFinishState == true,

        isPassed = viewModel.passed,

        crossroadFailed = viewModel.crossroadFailed,

        feedbackMessage = questionResult?.first
    )

    TestScreen(
        uiState = uiState,
        onStartClick = viewModel::startExam,
        onAnswerSelected = viewModel::onAnswerSelected,
        onConfirmClick = viewModel::onConfirmClicked,
        onCloseClick = onCloseClick
    )
}