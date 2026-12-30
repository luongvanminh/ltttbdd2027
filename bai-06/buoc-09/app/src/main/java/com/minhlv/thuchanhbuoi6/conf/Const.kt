package com.minhlv.thuchanhbuoi6.conf

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

const val URL_PRODUCT_IMG = "images/products/"

val TitleStyle = TextStyle(
    fontSize = 32.sp,
    lineHeight = 40.sp,
    color = Color(0xFF0B07E9)
)

// 30190000 -> 30,190,000
fun formatPrice(price: Int): String =
    DecimalFormat("#,###.###", DecimalFormatSymbols(Locale.US)).format(price)
