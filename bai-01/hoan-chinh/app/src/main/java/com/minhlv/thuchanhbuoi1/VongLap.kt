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

// Bài 12
fun bai12(x: Int, y: Int) {
    if (y < 0) {
        log("y phải không âm")
        return
    }
    var kq = 1L
    repeat(y) {
        kq *= x
    }
    log("Kết quả $x mũ $y là $kq")
}

// Bài 13
fun bai13(n: Int) {
    var tong = n      // số chai đã uống
    var voChai = n    // số vỏ đang có
    while (voChai >= 10) {
        val chaiMoi = voChai / 10 * 3
        tong += chaiMoi
        voChai = voChai % 10 + chaiMoi
    }
    log("n = $n -> m = $tong")
}

// Bài 14
fun bai14() {
    val danhSach = listOf(12, 7, -3, 25, 0, 8, 19)

    // a) forEach
    val sb = StringBuilder()
    danhSach.forEach { sb.append(it).append(' ') }
    log("Danh sách: ${sb.toString().trim()}")

    // b) continue và break
    var tong = 0
    for (so in danhSach) {
        if (so < 0) continue
        if (so == 0) break
        tong += so
    }
    log("Tổng các số dương trước số 0: $tong")

    // c) do-while
    var k = 0
    var luyThua = 1
    do {
        k++
        luyThua *= 2
    } while (luyThua <= 1000)
    log("2^$k = $luyThua")

    // d) nhãn outer@
    outer@ for (i in 1..9) {
        for (j in 1..9) {
            val tich = i * j
            if (tich > 30 && tich % 7 == 0) {
                log("Tích đầu tiên > 30 và chia hết cho 7: $i x $j = $tich")
                break@outer
            }
        }
    }
}
