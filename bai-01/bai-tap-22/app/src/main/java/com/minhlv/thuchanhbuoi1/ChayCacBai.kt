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

    tieuDe("Bài 15")
    log("Thành tiền: ${tinhThanhTien(15000)}")
    log("Thành tiền: ${tinhThanhTien(15000, 3)}")
    log("Thành tiền: ${tinhThanhTien(57000, giamGia = 10)}")
    log("Thành tiền: ${tinhThanhTien(28000, soLuong = 2, giamGia = 25)}")
    log("Lớn nhất: ${lonNhat(3, 9, 5)}")
    log("Lớn nhất: ${lonNhat(-1, -5, -3)}")

    tieuDe("Bài 16")
    bai16()

    tieuDe("Bài 18")
    bai18()

    tieuDe("Bài 21")
    bai21()

    tieuDe("Bài 22")
    bai22()
}
