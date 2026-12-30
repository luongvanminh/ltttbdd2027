package com.minhlv.productapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minhlv.productapp.ui.theme.ProductAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Theme do dự án tạo sẵn, tự đổi sáng tối theo máy
            ProductAppTheme(dynamicColor = false) {
                ProductListScreen()
            }
        }
    }
}
