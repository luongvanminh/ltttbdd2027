package com.minhlv.thuchanhbuoi8

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi8.data.viewmodel.AuthViewModel
import com.minhlv.thuchanhbuoi8.page.auth.LoginScreen

@Composable
fun AppRoot(authViewModel: AuthViewModel = viewModel()) {
    val user by authViewModel.user.collectAsStateWithLifecycle()

    if (user == null) {
        LoginScreen()
    } else {
        AppNavigation()
    }
}
