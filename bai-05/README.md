# Bài 5. Chuyển màn hình, lưu thông tin tài khoản

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [buoc-10](buoc-10) | Làm xong Bước 10: ba màn hình, thanh dưới, biểu mẫu Register có các ô nhập, chưa có nút Save |
| [buoc-15](buoc-15) | Làm xong Bước 15: đăng ký, sửa, xóa tài khoản, lưu bằng SharedPreferences |
| [hoan-chinh](hoan-chinh) | Bài làm xong toàn bộ |
| [du-lieu](du-lieu) | Banner, 3 hình đại diện, 12 logo, file `Category.kt` |
| [swift](swift) | Code cho iPhone, mở bằng Xcode trên máy Mac |

Mỗi thư mục code là một dự án riêng, mở bằng Android Studio. Riêng thư mục `swift` mở bằng Xcode.

Cách tải về và chạy: xem [trang chính](../README.md#tải-code-về-và-chạy).

## Đưa hình và dữ liệu vào dự án của bạn

1. Mở thư mục `du-lieu` của bài này trong bản đã tải về.
2. Trong Android Studio, đổi khung bên trái từ **Android** sang **Project**, rồi mở `app`, `src`, `main`.
3. Bấm chuột phải vào thư mục `main`, chọn **Open In**, chọn **Explorer**. Trong cửa sổ vừa hiện, mở thư mục `main` rồi kéo thư mục `assets` của `du-lieu` vào đó. Nếu `main` đã có `assets` thì chọn gộp vào.
4. Chạy lại app.

**Kiểm tra:** trong `app/src/main/assets/images` thấy các file hình. Giữ nguyên tên file và tên thư mục, vì code gọi hình theo đúng tên đó.

File `Category.kt` là danh sách 12 hãng thời trang, thể thao. Đây là file viết ở Bước 4 của bài, để bạn đối chiếu.

## Bị lỗi giữa chừng thì làm tiếp từ đâu

| Lỗi ở bước | Mở thư mục | Làm tiếp từ |
|---|---|---|
| 11 đến 15 | [buoc-10](buoc-10) | Bước 11 |
| 16 trở đi | [buoc-15](buoc-15) | Bước 16 |

Xem từng bước ở [trang chính](../README.md#đang-làm-giữa-chừng-thì-bị-lỗi-làm-tiếp-từ-mốc-gần-nhất).
