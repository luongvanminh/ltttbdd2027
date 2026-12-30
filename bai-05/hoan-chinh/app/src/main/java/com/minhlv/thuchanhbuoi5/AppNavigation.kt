package com.minhlv.thuchanhbuoi5

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.minhlv.thuchanhbuoi5.data.local.AccountStore
import com.minhlv.thuchanhbuoi5.page.RegisterScreen
import kotlinx.coroutines.launch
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
    val context = LocalContext.current
    val store = remember { AccountStore(context) }
    val scope = rememberCoroutineScope()    // để gọi các hàm suspend của AccountStore

    // Tài khoản hiện tại: đọc từ DataStore dưới dạng Flow rồi đổi thành State.
    // Dữ liệu trong DataStore thay đổi thì account tự cập nhật, các màn hình tự vẽ lại.
    val account by store.account.collectAsState(initial = null)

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
                    onDelete = {
                        scope.launch {
                            store.delete()
                            Toast.makeText(context, "Account deleted", Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                )
            }
            entry<RegisterKey> { key ->
                RegisterScreen(
                    // Sửa thông tin thì điền sẵn dữ liệu cũ, đăng ký mới thì để trống
                    initial = if (key.isEdit) account else null,
                    onBack = goBack,
                    onSave = { newAccount ->
                        scope.launch {
                            store.save(newAccount)      // ghi xong mới quay lại
                            Toast.makeText(context, "Account saved", Toast.LENGTH_SHORT)
                                .show()
                            goBack()
                        }
                    }
                )
            }
        }
    )
}
