# Bài 4. Danh sách và thanh điều hướng dưới

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [buoc-08](buoc-08) | Làm xong Bước 8: danh sách hãng |
| [buoc-12](buoc-12) | Làm xong Bước 12: danh sách sản phẩm |
| [hoan-chinh](hoan-chinh) | Bài làm xong toàn bộ |
| [du-lieu](du-lieu) | 2 file JSON, 12 logo, 120 hình sản phẩm |
| [swift](swift) | Code cho iPhone, mở bằng Xcode trên máy Mac |

Mỗi thư mục code là một dự án riêng, mở bằng Android Studio. Riêng thư mục `swift` mở bằng Xcode.

Cách tải về và chạy: xem [trang chính](../README.md#tải-code-về-và-chạy).

## Đưa hình và dữ liệu vào dự án của bạn

1. Mở thư mục `du-lieu` của bài này trong bản đã tải về.
2. Trong Android Studio, đổi khung bên trái từ **Android** sang **Project**, rồi mở `app`, `src`, `main`.
3. Bấm chuột phải vào thư mục `main`, chọn **Open In**, chọn **Explorer**. Trong cửa sổ vừa hiện, mở thư mục `main` rồi kéo thư mục `assets` của `du-lieu` vào đó. Nếu `main` đã có `assets` thì chọn gộp vào.
4. Chạy lại app.

**Kiểm tra:** trong `app/src/main/assets/images` thấy các file hình. Giữ nguyên tên file và tên thư mục, vì code gọi hình theo đúng tên đó.

## Bị lỗi giữa chừng thì làm tiếp từ đâu

| Lỗi ở bước | Mở thư mục | Làm tiếp từ |
|---|---|---|
| 9 đến 12 | [buoc-08](buoc-08) | Bước 9 |
| 13 trở đi | [buoc-12](buoc-12) | Bước 13 |

Nếu bạn bỏ qua Bước 9 đến 12 để làm Bước 13 trước, hãy mở `buoc-08` rồi làm tiếp từ Bước 13.

Ở hai mốc này `MainActivity.kt` tạm gọi `CategoryScreen()` hoặc `ProductScreen()`, vì `MainPage` đến Bước 14 mới có. Khi làm tới Bước 14, bạn đổi lại thành `MainPage()`.

Xem từng bước ở [trang chính](../README.md#đang-làm-giữa-chừng-thì-bị-lỗi-làm-tiếp-từ-mốc-gần-nhất).
