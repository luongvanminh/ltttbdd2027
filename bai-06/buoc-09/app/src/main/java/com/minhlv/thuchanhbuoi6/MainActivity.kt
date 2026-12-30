package com.minhlv.thuchanhbuoi6

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minhlv.thuchanhbuoi6.page.MainPage
import com.minhlv.thuchanhbuoi6.ui.theme.ThucHanhBuoi6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Giờ và pin luôn màu đậm, dễ thấy trên nền sáng kể cả khi máy ở chế độ tối
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            ThucHanhBuoi6Theme(darkTheme = false, dynamicColor = false) {
                MainPage()
            }
        }
    }
}
