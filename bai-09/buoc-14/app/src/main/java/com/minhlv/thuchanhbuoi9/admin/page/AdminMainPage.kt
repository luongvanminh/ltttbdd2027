package com.minhlv.thuchanhbuoi9.admin.page

import androidx.compose.runtime.Composable
import com.minhlv.thuchanhbuoi9.data.model.UserModel
import com.minhlv.thuchanhbuoi9.page.common.AccountScreen
import com.minhlv.thuchanhbuoi9.page.common.ComingSoon
import com.minhlv.thuchanhbuoi9.page.common.TabScaffold

// Màn hình chính của khu quản trị
@Composable
fun AdminMainPage(user: UserModel) {
    TabScaffold { index ->
        when (index) {
            0 -> AdminHomeScreen(user)
            3 -> AccountScreen(user)
            else -> ComingSoon()
        }
    }
}
