package com.minhlv.thuchanhbuoi5

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.minhlv.thuchanhbuoi5.data.model.Account
import com.minhlv.thuchanhbuoi5.page.RegisterScreen
import kotlinx.serialization.Serializable

// Mỗi màn hình là một "khóa" (NavKey). Khóa dạng data class có thể mang dữ liệu
// truyền sang màn hình đó.

// Màn hình chính (3 mục Home, Category, Account), không mang dữ liệu
@Serializable
data object MainKey : NavKey

// Màn hình đăng ký; isEdit là dữ liệu truyền đi: true nếu mở để sửa thông tin
@Serializable
data class RegisterKey(val isEdit: Boolean = false) : NavKey

@Composable
fun AppNavigation() {
    // Tài khoản hiện tại đặt ở đây để mọi màn hình dùng chung (state hoisting).
    // Bước này mới giữ trong bộ nhớ, tắt ứng dụng là mất.
    var account by remember { mutableStateOf<Account?>(null) }

    // Back stack: danh sách các màn hình đang mở, phần tử cuối là màn hình đang hiện
    val backStack = rememberNavBackStack(MainKey)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    NavDisplay(
        backStack = backStack,
        onBack = goBack,
        entryProvider = entryProvider {
            entry<MainKey> {
                MainPage(
                    account = account,
                    onRegister = { backStack.add(RegisterKey()) },
                    onEdit = { backStack.add(RegisterKey(isEdit = true)) },
                    onDelete = { account = null }
                )
            }
            entry<RegisterKey> { key ->
                RegisterScreen(
                    // Sửa thông tin thì điền sẵn dữ liệu cũ, đăng ký mới thì để trống
                    initial = if (key.isEdit) account else null,
                    onBack = goBack,
                    onSave = { newAccount ->
                        account = newAccount
                        goBack()
                    }
                )
            }
        }
    )
}
