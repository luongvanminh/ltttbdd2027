package com.minhlv.thuchanhbuoi9.page

import androidx.compose.runtime.Composable
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.page.common.AccountScreen
import com.minhlv.thuchanhbuoi9.page.common.ComingSoon
import com.minhlv.thuchanhbuoi9.page.common.TabScaffold

// Màn hình chính của người dùng
@Composable
fun MainPage(user: UserModel) {
    TabScaffold { index ->
        when (index) {
            0 -> HomeScreen(user)
            3 -> AccountScreen(user)
            else -> ComingSoon()
        }
    }
}
