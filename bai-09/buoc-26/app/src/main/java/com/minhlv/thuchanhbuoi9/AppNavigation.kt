package com.minhlv.thuchanhbuoi9

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.page.MainPage
import com.minhlv.thuchanhbuoi9.page.common.AnimatedNavDisplay
import kotlinx.serialization.Serializable

// Điều hướng của khu người dùng
@Serializable
data object MainKey : NavKey

@Composable
fun AppNavigation(user: UserModel) {
    val backStack = rememberNavBackStack(MainKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    AnimatedNavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<MainKey> {
                MainPage(user)
            }
        }
    )
}
