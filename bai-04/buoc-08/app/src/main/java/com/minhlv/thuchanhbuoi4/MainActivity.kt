package com.minhlv.thuchanhbuoi4

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minhlv.thuchanhbuoi4.page.category.CategoryScreen
import com.minhlv.thuchanhbuoi4.ui.theme.ThucHanhBuoi4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Giờ và pin luôn màu đậm, dễ thấy trên nền sáng kể cả khi máy ở chế độ tối
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            // Tắt dark theme và dynamic color để màu giống nhau trên mọi máy
            ThucHanhBuoi4Theme(darkTheme = false, dynamicColor = false) {
                CategoryScreen()
            }
        }
    }
}
