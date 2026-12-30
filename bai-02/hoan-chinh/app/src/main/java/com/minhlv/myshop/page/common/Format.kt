package com.minhlv.myshop.page.common

import java.text.NumberFormat
import java.util.Locale

// Hàm mở rộng: 1250000L.toVnd() -> "1.250.000 đ"
fun Long.toVnd(): String =
    NumberFormat.getInstance(Locale.forLanguageTag("vi-VN")).format(this) + " đ"
