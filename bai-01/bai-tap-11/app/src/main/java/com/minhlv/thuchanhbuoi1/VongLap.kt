package com.minhlv.thuchanhbuoi1

// Bài 11
fun bai11(n: Int) {
    if (n < 1) {
        log("n phải là số nguyên dương")
        return
    }
    val sb = StringBuilder()
    for (i in 1..n) {
        sb.append(i).append(' ')
    }
    log(sb.toString().trim())
}
