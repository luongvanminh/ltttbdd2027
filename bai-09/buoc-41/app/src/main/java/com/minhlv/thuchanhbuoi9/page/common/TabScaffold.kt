@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoNavigationBar
import io.github.robinpcrd.cupertino.CupertinoNavigationBarItem
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.filled.House
import io.github.robinpcrd.cupertino.icons.filled.PersonCropCircle
import io.github.robinpcrd.cupertino.icons.filled.RectangleStack
import io.github.robinpcrd.cupertino.icons.filled.Shippingbox
import io.github.robinpcrd.cupertino.icons.outlined.House
import io.github.robinpcrd.cupertino.icons.outlined.PersonCropCircle
import io.github.robinpcrd.cupertino.icons.outlined.RectangleStack
import io.github.robinpcrd.cupertino.icons.outlined.Shippingbox

private data class NavItem(
    val label: String,
    val icon: ImageVector,          // biểu tượng khi chưa chọn (nét viền)
    val selectedIcon: ImageVector   // biểu tượng khi đang chọn (tô đặc)
)

private val navItems = listOf(
    NavItem("Home", CupertinoIcons.Outlined.House, CupertinoIcons.Filled.House),
    NavItem("Category", CupertinoIcons.Outlined.RectangleStack, CupertinoIcons.Filled.RectangleStack),
    NavItem("Product", CupertinoIcons.Outlined.Shippingbox, CupertinoIcons.Filled.Shippingbox),
    NavItem("User", CupertinoIcons.Outlined.PersonCropCircle, CupertinoIcons.Filled.PersonCropCircle)
)

// Khung màn hình chính có 4 mục: Home, Category, Product, User.
// Hai khu admin và người dùng cùng dùng khung này, chỉ khác nội dung từng mục.
@Composable
fun TabScaffold(content: @Composable (Int) -> Unit) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    CupertinoScaffold(
        // Mỗi màn hình con tự có thanh tiêu đề riêng
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            // Trong thư viện này, NavigationBar là thanh điều hướng phía dưới
            CupertinoNavigationBar(isTranslucent = false) {
                navItems.forEachIndexed { index, item ->
                    val selected = selectedIndex == index
                    CupertinoNavigationBarItem(
                        selected = selected,
                        onClick = { selectedIndex = index },
                        icon = {
                            CupertinoIcon(
                                if (selected) item.selectedIcon else item.icon,
                                contentDescription = null
                            )
                        },
                        label = { CupertinoText(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        AnimatedContent(
            targetState = selectedIndex,
            modifier = Modifier.padding(innerPadding),
            transitionSpec = {
                // Sang tab bên phải thì trượt từ phải vào, ngược lại trượt từ trái vào
                val direction = if (targetState > initialState) 1 else -1
                (slideInHorizontally { direction * it / 4 } + fadeIn()) togetherWith
                    (slideOutHorizontally { -direction * it / 4 } + fadeOut())
            },
            label = "tab"
        ) { index ->
            content(index)
        }
    }
}
