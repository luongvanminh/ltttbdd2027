package com.minhlv.thuchanhonline2

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.minhlv.thuchanhonline2.model.ShopViewModel
import com.minhlv.thuchanhonline2.page.ListScreen
import com.minhlv.thuchanhonline2.page.OutfitScreen
import com.minhlv.thuchanhonline2.page.PhotoScreen
import kotlinx.serialization.Serializable

@Serializable
data object ListKey : NavKey

// Mang theo mã sản phẩm sang màn hình xem ảnh
@Serializable
data class PhotoKey(val productId: Int) : NavKey

@Serializable
data object OutfitKey : NavKey

private const val SLIDE_TIME = 350

@Composable
fun AppNav() {
    val viewModel: ShopViewModel = viewModel()
    val backStack = rememberNavBackStack(ListKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    NavDisplay(
        backStack = backStack,
        onBack = goBack,
        // Mở màn hình mới: trượt từ phải vào
        transitionSpec = {
            slideInHorizontally(tween(SLIDE_TIME)) { it } togetherWith
                slideOutHorizontally(tween(SLIDE_TIME)) { -it / 3 }
        },
        // Bấm nút quay lại: trượt ngược
        popTransitionSpec = {
            slideInHorizontally(tween(SLIDE_TIME)) { -it / 3 } togetherWith
                slideOutHorizontally(tween(SLIDE_TIME)) { it }
        },
        // Vuốt từ cạnh màn hình để quay lại: hình chạy theo ngón tay
        predictivePopTransitionSpec = {
            slideInHorizontally(tween(SLIDE_TIME)) { -it / 3 } togetherWith
                slideOutHorizontally(tween(SLIDE_TIME)) { it }
        },
        entryProvider = entryProvider {
            entry<ListKey> {
                ListScreen(
                    viewModel = viewModel,
                    onOpenPhoto = { id -> backStack.add(PhotoKey(id)) },
                    onOpenOutfit = { backStack.add(OutfitKey) }
                )
            }
            entry<PhotoKey> { key ->
                PhotoScreen(productId = key.productId, onBack = goBack)
            }
            entry<OutfitKey> {
                OutfitScreen(onBack = goBack)
            }
        }
    )
}
