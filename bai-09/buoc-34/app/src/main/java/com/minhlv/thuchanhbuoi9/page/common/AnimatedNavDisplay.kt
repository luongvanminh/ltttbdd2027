package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.metadata
import androidx.navigation3.ui.NavDisplay

// Hiệu ứng riêng cho một số màn hình: trượt từ dưới lên, đóng thì trượt xuống
val slideUp = metadata {
    put(NavDisplay.TransitionKey) {
        slideInVertically(tween(400)) { it } togetherWith
            ExitTransition.KeepUntilTransitionsFinished
    }
    put(NavDisplay.PopTransitionKey) {
        EnterTransition.None togetherWith slideOutVertically(tween(400)) { it }
    }
    put(NavDisplay.PredictivePopTransitionKey) {
        EnterTransition.None togetherWith slideOutVertically(tween(400)) { it }
    }
}

// NavDisplay kèm sẵn hiệu ứng chuyển màn hình, dùng chung cho hai khu
@Composable
fun AnimatedNavDisplay(
    backStack: List<NavKey>,
    onBack: () -> Unit,
    entryProvider: (NavKey) -> NavEntry<NavKey>
) {
    NavDisplay(
        backStack = backStack,
        onBack = onBack,
        // Mở màn hình mới: trượt từ phải vào
        transitionSpec = {
            slideInHorizontally(tween(350)) { it } togetherWith
                slideOutHorizontally(tween(350)) { -it / 3 }
        },
        // Quay lại: trượt ngược
        popTransitionSpec = {
            slideInHorizontally(tween(350)) { -it / 3 } togetherWith
                slideOutHorizontally(tween(350)) { it }
        },
        // Vuốt từ cạnh màn hình để quay lại
        predictivePopTransitionSpec = {
            slideInHorizontally(tween(350)) { -it / 3 } togetherWith
                slideOutHorizontally(tween(350)) { it }
        },
        entryProvider = entryProvider
    )
}
