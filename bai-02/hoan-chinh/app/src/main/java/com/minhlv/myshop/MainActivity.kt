package com.minhlv.myshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.minhlv.myshop.page.Lab2Screen
import com.minhlv.myshop.ui.theme.MyShopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var dynamicColor by rememberSaveable { mutableStateOf(false) }
            MyShopTheme(dynamicColor = dynamicColor) {
                Lab2Screen(
                    dynamicColor = dynamicColor,
                    onDynamicColorChange = { dynamicColor = it }
                )
            }
        }
    }
}
