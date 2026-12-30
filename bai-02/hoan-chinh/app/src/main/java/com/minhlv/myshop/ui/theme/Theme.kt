package com.minhlv.myshop.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Indigo40, onPrimary = Color.White,
    secondary = Teal40, onSecondary = Color.White,
    tertiary = Orange40, onTertiary = Color.White,
    error = Red40, onError = Color.White
)

private val DarkColors = darkColorScheme(
    primary = Indigo80, onPrimary = Indigo20,
    secondary = Teal80, onSecondary = Teal20,
    tertiary = Orange80, onTertiary = Orange20,
    error = Red80, onError = Red20
)

@Composable
fun MyShopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),   // theo cài đặt của thiết bị
    dynamicColor: Boolean = false,                // false: giữ màu thương hiệu
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        darkTheme -> DarkColors
        else -> LightColors
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
