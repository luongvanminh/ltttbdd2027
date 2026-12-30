# Bài 9. App bán hàng hoàn chỉnh, giao diện kiểu iOS

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [buoc-14](buoc-14) | Làm xong Bước 14: đăng ký, đăng nhập, khu người dùng và khu quản trị |
| [buoc-20](buoc-20) | Làm xong Bước 20: quản lý danh mục trong khu quản trị |
| [buoc-26](buoc-26) | Làm xong Bước 26: quản lý sản phẩm trong khu quản trị, mỗi sản phẩm có nhiều hình |
| [buoc-34](buoc-34) | Làm xong Bước 34: xem sản phẩm, giỏ hàng, đánh giá |
| [buoc-41](buoc-41) | Làm xong Bước 41: đặt hàng và xem đơn hàng |
| [hoan-chinh](hoan-chinh) | Bài làm xong toàn bộ |
| [du-lieu](du-lieu) | 120 hình sản phẩm, 226 hình phụ, ảnh mặc định, các file SQL |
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

Ở Bài 9, đăng nhập `admin` rồi mới mở mục Category. Nạp theo bảng dưới đây, riêng `7_product_images.sql` nạp ngay sau `2_product.sql`.

| File | Nạp khi làm tới |
|---|---|
| `1_category.sql` | Bước 20 |
| `2_product.sql`, `7_product_images.sql` | Bước 26 |
| `3_users.sql`, `4_ratings.sql` | Bước 34 |
| `5_orders.sql`, `6_order_items.sql` | Bước 41 |

Báo `UNIQUE constraint failed: users.username` nghĩa là bạn đã đăng ký tài khoản trùng tên, ví dụ `minhlv`. Chạy `DELETE FROM users WHERE username = 'minhlv';` rồi nạp lại. Báo `UNIQUE constraint failed: orders.id` nghĩa là đã có đơn mua thử. Chạy `DELETE FROM order_items;`, rồi `DELETE FROM orders;`, sau đó nạp lại.

## Bị lỗi giữa chừng thì làm tiếp từ đâu

| Lỗi ở bước | Mở thư mục | Làm tiếp từ |
|---|---|---|
| 15 đến 20 | [buoc-14](buoc-14) | Bước 15 |
| 21 đến 26 | [buoc-20](buoc-20) | Bước 21 |
| 27 đến 34 | [buoc-26](buoc-26) | Bước 27 |
| 35 đến 41 | [buoc-34](buoc-34) | Bước 35 |
| 42 trở đi | [buoc-41](buoc-41) | Bước 42 |

**Trước khi chạy:** gỡ ứng dụng của bài này trên máy ảo (giữ biểu tượng ứng dụng, chọn **Uninstall**). Cơ sở dữ liệu của bản bạn đang làm có thể mới hơn bản ở mốc, không gỡ thì ứng dụng bị dừng ngay khi mở dữ liệu. Gỡ xong thì dữ liệu cũ mất, bạn nạp lại bằng các file SQL trong `du-lieu/sql`.

Xem từng bước ở [trang chính](../README.md#đang-làm-giữa-chừng-thì-bị-lỗi-làm-tiếp-từ-mốc-gần-nhất).
