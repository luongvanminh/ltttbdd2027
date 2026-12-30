@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minhlv.thuchanhbuoi9.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi9.data.helper.SessionManager
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.lightColorScheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        DatabaseService.init(applicationContext)   // Khởi tạo database
        SessionManager.init(applicationContext)    // Đọc phiên đăng nhập
        // Giờ và pin luôn màu đậm, dễ thấy trên nền sáng kể cả khi máy ở chế độ tối
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            CupertinoTheme(colorScheme = lightColorScheme()) {
                AppRoot()
            }
        }
    }
}
