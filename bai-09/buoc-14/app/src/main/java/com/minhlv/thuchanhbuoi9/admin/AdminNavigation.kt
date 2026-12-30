package com.minhlv.thuchanhbuoi9.admin

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import com.minhlv.thuchanhbuoi9.admin.page.AdminMainPage
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.page.common.AnimatedNavDisplay
import kotlinx.serialization.Serializable

// Điều hướng của khu quản trị
@Serializable
data object AdminMainKey : NavKey

@Composable
fun AdminNavigation(user: UserModel) {
    val backStack = rememberNavBackStack(AdminMainKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    AnimatedNavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<AdminMainKey> {
                AdminMainPage(user)
            }
        }
    )
}
