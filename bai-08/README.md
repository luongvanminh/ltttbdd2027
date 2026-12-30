# Bài 8. Cơ sở dữ liệu Room

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [buoc-16](buoc-16) | Làm xong Bước 16: xem, thêm danh mục, lưu bằng Room |
| [buoc-18](buoc-18) | Làm xong Bước 18: xóa và sửa danh mục |
| [buoc-27](buoc-27) | Làm xong Bước 27: quản lý sản phẩm, xem chi tiết sản phẩm |
| [hoan-chinh](hoan-chinh) | Bài làm xong toàn bộ |
| [du-lieu](du-lieu) | 120 hình sản phẩm, ảnh mặc định, các file SQL |
| [swift](swift) | Code cho iPhone, mở bằng Xcode trên máy Mac |

Mỗi thư mục code là một dự án riêng, mở bằng Android Studio. Riêng thư mục `swift` mở bằng Xcode.

Cách tải về và chạy: xem [trang chính](../README.md#tải-code-về-và-chạy).

## Đưa hình và dữ liệu vào dự án của bạn

1. Mở thư mục `du-lieu` của bài này trong bản đã tải về.
2. Trong Android Studio, đổi khung bên trái từ **Android** sang **Project**, rồi mở `app`, `src`, `main`.
3. Bấm chuột phải vào thư mục `main`, chọn **Open In**, chọn **Explorer**. Trong cửa sổ vừa hiện, mở thư mục `main` rồi kéo thư mục `assets` của `du-lieu` vào đó. Nếu `main` đã có `assets` thì chọn gộp vào.
4. Chạy lại app.

**Kiểm tra:** trong `app/src/main/assets/images` thấy các file hình. Giữ nguyên tên file và tên thư mục, vì code gọi hình theo đúng tên đó.

## Nạp dữ liệu SQL

App tự tạo bảng, bạn chỉ nạp dữ liệu vào bảng sau khi đã làm tới bước tạo bảng đó.

1. Chạy app trên máy ảo Android 8.0 (API 26) trở lên. Mở mục **Category** một lần và để app chạy.
2. Trong Android Studio chọn **View**, **Tool Windows**, **App Inspection**, rồi mở thẻ **Database Inspector**.
3. Bấm **Open New Query tab**, chọn database `db_product_room.db`.
4. Mở từng file trong `du-lieu/sql` theo thứ tự số ở đầu tên. Xem các lệnh trong file, đưa vào ô trống của thẻ truy vấn rồi bấm **Run**, mỗi lần một file.
5. Tắt app rồi mở lại.

**Kiểm tra:** mục Category có 12 thương hiệu.

Không dùng file trong thư mục `tron_bo` ở đây, file đó dành cho phần mềm DB Browser for SQLite. Hai file trong `xoa_du_lieu` xóa hết danh mục và sản phẩm đang có, chỉ dùng khi muốn nạp lại từ đầu.

| File | Nạp khi làm tới |
|---|---|
| `1_category.sql` | Bước 16 |
| `2_product.sql` | Bước 25 |
| `3_users.sql` | Bước 34 |

Báo `UNIQUE constraint failed` nghĩa là bảng đang có dữ liệu thêm thử trùng số. Chạy `DELETE FROM category;` (hoặc `product`, `users`) rồi nạp lại.

Báo `FOREIGN KEY constraint failed` nghĩa là bảng danh mục chưa đủ 12 thương hiệu. Nạp `1_category.sql` trước rồi mới tới `2_product.sql`.

## Bị lỗi giữa chừng thì làm tiếp từ đâu

| Lỗi ở bước | Mở thư mục | Làm tiếp từ |
|---|---|---|
| 17 đến 18 | [buoc-16](buoc-16) | Bước 17 |
| 19 đến 27 | [buoc-18](buoc-18) | Bước 19 |
| 28 trở đi | [buoc-27](buoc-27) | Bước 28 |

**Trước khi chạy:** gỡ ứng dụng của bài này trên máy ảo (giữ biểu tượng ứng dụng, chọn **Uninstall**). Cơ sở dữ liệu của bản bạn đang làm có thể mới hơn bản ở mốc, không gỡ thì ứng dụng bị dừng ngay khi mở dữ liệu. Gỡ xong thì dữ liệu cũ mất, bạn nạp lại bằng các file SQL trong `du-lieu/sql`.

Xem từng bước ở [trang chính](../README.md#đang-làm-giữa-chừng-thì-bị-lỗi-làm-tiếp-từ-mốc-gần-nhất).
