package com.minhlv.thuchanhbuoi9

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.admin.AdminNavigation
import com.minhlv.thuchanhbuoi9.data.viewmodel.AuthViewModel
import com.minhlv.thuchanhbuoi9.notification.RequestNotificationPermission
import com.minhlv.thuchanhbuoi9.page.auth.LoginScreen
import com.minhlv.thuchanhbuoi9.page.auth.RegisterScreen
import com.minhlv.thuchanhbuoi9.page.common.LoadingBox

@Composable
fun AppRoot(authViewModel: AuthViewModel = viewModel()) {
    val isChecking by authViewModel.isChecking.collectAsStateWithLifecycle()
    val user by authViewModel.user.collectAsStateWithLifecycle()

    RequestNotificationPermission()     // xin quyền hiện thông báo

    if (isChecking) {
        LoadingBox()
    } else {
        // Mờ dần khi đăng nhập hoặc đăng xuất
        Crossfade(targetState = user, label = "root") { current ->
            // Đăng nhập xong: mở đúng khu theo vai trò của tài khoản
            when {
                current == null -> AuthScreen(authViewModel)
                current.isAdmin -> AdminNavigation(current)     // thư mục admin
                else -> AppNavigation(current)                  // khu người dùng
            }
        }
    }
}

// Chuyển giữa màn hình đăng nhập và đăng ký
@Composable
private fun AuthScreen(authViewModel: AuthViewModel) {
    var isRegister by rememberSaveable { mutableStateOf(false) }
    val toggle: () -> Unit = {
        authViewModel.clearMessage()
        isRegister = !isRegister
    }

    AnimatedContent(
        targetState = isRegister,
        transitionSpec = {
            if (targetState) {
                slideInHorizontally { it } + fadeIn() togetherWith slideOutHorizontally { -it }
            } else {
                slideInHorizontally { -it } + fadeIn() togetherWith slideOutHorizontally { it }
            }
        },
        label = "auth"
    ) { register ->
        if (register) {
            BackHandler(onBack = toggle)    // nút Back của máy: quay về đăng nhập
            RegisterScreen(onBack = toggle)
        } else {
            LoginScreen(onRegister = toggle)
        }
    }
}
