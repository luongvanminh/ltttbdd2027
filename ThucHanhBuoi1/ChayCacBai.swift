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
}
