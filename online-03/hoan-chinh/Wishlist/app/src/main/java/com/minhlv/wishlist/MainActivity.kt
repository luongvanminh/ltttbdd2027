package com.minhlv.wishlist

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.minhlv.wishlist.ui.theme.WishlistTheme

class MainActivity : ComponentActivity() {
    private val askPermissions =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()                          // phải gọi trước super.onCreate
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val wanted = buildList {
            if (Build.VERSION.SDK_INT >= 33) add(Manifest.permission.POST_NOTIFICATIONS)
            if (Build.VERSION.SDK_INT >= 37) add(Manifest.permission.ACCESS_LOCAL_NETWORK)
        }
        if (wanted.isNotEmpty()) askPermissions.launch(wanted.toTypedArray())
        if (Settings(this).pushEnabled) {              // lần trước đang bật thì bật lại
            ContextCompat.startForegroundService(this, Intent(this, PushService::class.java))
        }
        setContent {
            WishlistTheme {
                WishlistApp()
            }
        }
    }
}
