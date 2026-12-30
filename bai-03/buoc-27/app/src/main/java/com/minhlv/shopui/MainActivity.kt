package com.minhlv.shopui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.minhlv.shopui.ui.AppRoot
import com.minhlv.shopui.ui.theme.ShopUILabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShopUILabTheme {
                AppRoot()
            }
        }
    }
}
