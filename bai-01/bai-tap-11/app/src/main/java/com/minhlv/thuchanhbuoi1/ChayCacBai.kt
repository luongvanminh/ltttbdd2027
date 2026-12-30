package com.minhlv.thuchanhbuoi1

// Gọi lần lượt các bài chỉ cần code. Kết quả xem ở Logcat (lọc tag:BT1).
fun chayCacBai() {
    tieuDe("Bắt đầu")

    tieuDe("Bài 6")
    bai6("Lương Văn Minh", "minh@huflit.edu.vn")
    bai6(null, "abc")
    bai6("Bình", null)

    tieuDe("Bài 7")
    bai7(7)
    bai7(-4)
    bai7(0)

    tieuDe("Bài 11")
    bai11(5)
    bai11(10)
    bai11(0)
}
