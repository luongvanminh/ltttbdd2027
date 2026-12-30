package com.minhlv.wishlist

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import com.minhlv.wishlist.ui.theme.WishlistTheme

class MainActivity : ComponentActivity() {
    private val askPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= 33) {             // từ Android 13 mới phải hỏi
            askPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        setContent {
            WishlistTheme {
                WishlistApp()
            }
        }
    }
}
