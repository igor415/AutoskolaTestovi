package com.varivoda.igor.autokola_testovi2019.ui.shared

import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun <T> AnimatedQuestionContent(
    question: T,
    questionKey: (T) -> Any?,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit
) {
    AnimatedContent(
        targetState = question,
        modifier = modifier,
        contentKey = questionKey,
        transitionSpec = {

            (
                    fadeIn(tween(220)) +
                            slideInHorizontally(
                                animationSpec = tween(220),
                                initialOffsetX = { it / 12 }
                            )
                    ) togetherWith (
                    fadeOut(tween(150)) +
                            slideOutHorizontally(
                                animationSpec = tween(150),
                                targetOffsetX = { -it / 12 }
                            )
                    )
        },
        label = "QuestionTransition"
    ) { animatedQuestion ->
        content(animatedQuestion)
    }
}