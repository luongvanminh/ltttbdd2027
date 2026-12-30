@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.helper.SessionManager
import com.minhlv.thuchanhbuoi9.data.viewmodel.AuthViewModel
import com.minhlv.thuchanhbuoi9.notification.NotificationRouter
import com.minhlv.thuchanhbuoi9.notification.Notifier
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.lightColorScheme

class MainActivity : ComponentActivity() {
    // Cùng một đối tượng với viewModel() dùng trong Compose
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        // Phải gọi trước super.onCreate
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        DatabaseService.init(applicationContext)   // Khởi tạo database
        SessionManager.init(applicationContext)    // Đọc phiên đăng nhập
        Notifier.init(applicationContext)          // Tạo kênh thông báo
        // Ứng dụng được mở bằng cách bấm vào thông báo
        if (savedInstanceState == null) NotificationRouter.handle(intent)
        // Giữ splash screen đến khi đọc xong phiên đăng nhập
        splashScreen.setKeepOnScreenCondition { authViewModel.isChecking.value }
        // Hiệu ứng mờ dần khi splash screen biến mất
        splashScreen.setOnExitAnimationListener { splash ->
            splash.view.animate()
                .alpha(0f)
                .setDuration(300L)
                .withEndAction { splash.remove() }
                .start()
        }
        // Giờ và pin luôn màu đậm, dễ thấy trên nền sáng kể cả khi máy ở chế độ tối
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            CupertinoTheme(colorScheme = lightColorScheme()) {
                AppRoot(authViewModel)
            }
        }
    }

    // Ứng dụng đang mở mà người dùng bấm vào thông báo
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        NotificationRouter.handle(intent)
    }
}
