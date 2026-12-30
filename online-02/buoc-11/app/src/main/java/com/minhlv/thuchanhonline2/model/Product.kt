package com.minhlv.thuchanhonline2.model

import androidx.annotation.DrawableRes
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class Product(
    val id: Int,
    val name: String,
    val price: Int,
    val desc: String,
    @DrawableRes val image: Int
)

// 3290000 thành 3,290,000 đ
fun formatPrice(price: Int): String =
    DecimalFormat("#,###", DecimalFormatSymbols(Locale.US)).format(price) + " đ"
