package com.minhlv.thuchanhonline2

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.minhlv.thuchanhonline2.ui.theme.ThucHanhOnline2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Giờ và pin luôn màu đậm vì ứng dụng nền sáng
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            ThucHanhOnline2Theme(darkTheme = false, dynamicColor = false) {
                Surface(modifier = Modifier.fillMaxSize()) { AppNav() }
            }
        }
    }
}
