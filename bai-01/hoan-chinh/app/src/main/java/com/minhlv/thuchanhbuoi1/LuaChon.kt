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

// Bài 8
fun bai8(thang: Int) {
    val ten: String? = when (thang) {
        1 -> "January"
        2 -> "February"
        3 -> "March"
        4 -> "April"
        5 -> "May"
        6 -> "June"
        7 -> "July"
        8 -> "August"
        9 -> "September"
        10 -> "October"
        11 -> "November"
        12 -> "December"
        else -> null
    }
    if (ten == null) {
        log("Số $thang không thuộc đoạn [1, 12]")
    } else {
        log("Tháng $thang: $ten")
    }
}

// Bài 9
fun bai9(n: Int) {
    val ketQua = when {
        n < 0 || n > 100 -> "n không thuộc [0, 100]"
        n <= 25 -> "n thuộc [0, 25]"
        n <= 50 -> "n thuộc (25, 50]"
        n <= 75 -> "n thuộc (50, 75]"
        else -> "n thuộc (75, 100]"
    }
    log(ketQua)
}

// Bài 10
fun bai10(a: Double, b: Double, c: Double) {
    if (a == 0.0) {
        when {
            b != 0.0 -> log("Phương trình bậc nhất có nghiệm x: ${-c / b}")
            c == 0.0 -> log("Phương trình có vô số nghiệm")
            else -> log("Phương trình vô nghiệm")
        }
        return
    }
    val delta = b * b - 4 * a * c
    when {
        delta < 0 -> log("Phương trình vô nghiệm")
        delta == 0.0 -> log("Phương trình có nghiệm kép x = ${-b / (2 * a)}")
        else -> {
            val x1 = (-b + sqrt(delta)) / (2 * a)
            val x2 = (-b - sqrt(delta)) / (2 * a)
            log("Phương trình có hai nghiệm phân biệt")
            log("x1 = $x1")
            log("x2 = $x2")
        }
    }
}
