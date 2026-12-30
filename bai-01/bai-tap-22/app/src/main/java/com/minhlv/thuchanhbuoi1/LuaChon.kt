package com.minhlv.thuchanhbuoi1

import kotlin.math.sqrt

// Bài 7
fun bai7(n: Int) {
    val dau = when {
        n < 0 -> "$n là số âm"
        n > 0 -> "$n là số dương"
        else -> "$n không âm cũng không dương"
    }
    log(dau)
    val chanLe = if (n % 2 == 0) "số chẵn" else "số lẻ"
    log("$n là $chanLe")
}
