package com.nelson.stockstar.core.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.IntOffset

@Composable
fun StockStarNavHost(navigator: StockStarNavigator) {
    val stack = navigator.stack
    val currentRoute = stack.lastOrNull()

    // Handle back press
    BackHandler(enabled = stack.size > 1) {
        navigator.pop()
    }

    if (currentRoute != null) {
        AnimatedContent(
            targetState = currentRoute,
            transitionSpec = {
                val direction = if (navigator.lastAction == NavAction.Pop) {
                    AnimatedContentTransitionScope.SlideDirection.Right
                } else {
                    AnimatedContentTransitionScope.SlideDirection.Left
                }
                val animationSpec = tween<IntOffset>(400)
                slideIntoContainer(direction, animationSpec) togetherWith slideOutOfContainer(direction, animationSpec)
            },
            label = "NavAnimation"
        ) { targetRoute ->
            RouteRegistry.Content(targetRoute)
        }
    }
}
