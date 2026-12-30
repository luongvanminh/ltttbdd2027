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

    tieuDe("Bài 2")
    bai2(7, 2)
    bai2(-9, 4)
    bai2(10, 0)

    tieuDe("Bài 3")
    bai3(5.0)
    bai3(1.5)
    bai3(-2.0)

    tieuDe("Bài 4")
    bai4(289)
    bai4(17)

    tieuDe("Bài 5")
    bai5(44, 6)
    bai5(50, 6)
    bai5(16, 4)
    bai5(30, 0)

    tieuDe("Bài 8")
    bai8(9)
    bai8(12)
    bai8(13)

    tieuDe("Bài 9")
    for (n in listOf(-3, 0, 50, 76, 101)) {
        bai9(n)
    }

    tieuDe("Bài 10")
    bai10(0.0, 4.0, -8.0)
    bai10(1.0, -5.0, 6.0)
    bai10(1.0, 2.0, 1.0)
    bai10(1.0, 1.0, 1.0)
    bai10(0.0, 0.0, 5.0)
    bai10(0.0, 0.0, 0.0)

    tieuDe("Bài 12")
    bai12(7, 3)
    bai12(2, 10)
    bai12(5, 0)
    bai12(3, -1)

    tieuDe("Bài 13")
    bai13(10)
    bai13(24)
    bai13(1000)

    tieuDe("Bài 14")
    bai14()

    tieuDe("Bài 17")
    thuDangNhap("admin", "123456")
    thuDangNhap("admin", "abc")
    thuDangNhap("", "")

    tieuDe("Bài 19")
    bai19()

    tieuDe("Bài 20")
    bai20()

    tieuDe("Bài 23")
    bai23()

    tieuDe("Bài 24")
    bai24()

    tieuDe("Bài 27")
    log("Bài 27: ${tinhTien(listOf(2, 1, 0, 3, 0))}")
}
