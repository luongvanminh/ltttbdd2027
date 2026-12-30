// Gọi lần lượt các bài chỉ cần code. Kết quả xem ở khung Console của Xcode.
func chayCacBai() {
    tieuDe("Bắt đầu")

    tieuDe("Bài 6")
    bai6(hoTen: "Lương Văn Minh", email: "minh@huflit.edu.vn")
    bai6(hoTen: nil, email: "abc")
    bai6(hoTen: "Bình", email: nil)

    tieuDe("Bài 7")
    bai7(7)
    bai7(-4)
    bai7(0)

    tieuDe("Bài 11")
    bai11(5)
    bai11(10)
    bai11(0)

    tieuDe("Bài 15")
    log("Thành tiền: \(tinhThanhTien(donGia: 15000))")
    log("Thành tiền: \(tinhThanhTien(donGia: 15000, soLuong: 3))")
    log("Thành tiền: \(tinhThanhTien(donGia: 57000, giamGia: 10))")
    log("Thành tiền: \(tinhThanhTien(donGia: 28000, soLuong: 2, giamGia: 25))")
    log("Lớn nhất: \(lonNhat(3, 9, 5))")
    log("Lớn nhất: \(lonNhat(-1, -5, -3))")

    tieuDe("Bài 16")
    bai16()

    tieuDe("Bài 18")
    bai18()

    tieuDe("Bài 21")
    bai21()

    tieuDe("Bài 22")
    bai22()
}
