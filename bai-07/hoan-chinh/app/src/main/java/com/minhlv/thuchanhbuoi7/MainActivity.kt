package com.minhlv.thuchanhbuoi7

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minhlv.thuchanhbuoi7.data.helper.DatabaseService
import com.minhlv.thuchanhbuoi7.data.helper.SessionManager
import com.minhlv.thuchanhbuoi7.ui.theme.ThucHanhBuoi7Theme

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
            ThucHanhBuoi7Theme(darkTheme = false, dynamicColor = false) {
                AppRoot()
            }
        }
    }
}
