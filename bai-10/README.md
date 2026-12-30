# Bài 10. Gọi API

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [buoc-15](buoc-15) | Làm xong Bước 15: tải và hiện danh sách sản phẩm từ MockAPI |
| [buoc-18](buoc-18) | Làm xong Bước 18: thêm, sửa, xóa sản phẩm |
| [buoc-26](buoc-26) | Làm xong Bước 26: đổi nguồn dữ liệu sang DummyJSON |
| [hoan-chinh](hoan-chinh) | Bài làm xong toàn bộ |
| [du-lieu](du-lieu) | File `products.json` để đưa lên MockAPI, 120 hình dùng thêm nếu thích |
| [swift](swift) | Code cho iPhone, mở bằng Xcode trên máy Mac |

Mỗi thư mục code là một dự án riêng, mở bằng Android Studio. Riêng thư mục `swift` mở bằng Xcode.

Cách tải về và chạy: xem [trang chính](../README.md#tải-code-về-và-chạy).


## Dùng dữ liệu của bài

File `products.json` có 20 sản phẩm, dùng ở Bước 2 để đưa vào MockAPI. File này cũng có nút tải ngay trong file hướng dẫn Bài 10. Ảnh trong file là địa chỉ trên mạng, app tự tải khi chạy, nên bạn **không cần** đưa hình nào vào dự án.

Trong `Network.kt`, thay `xxxxxxxx` bằng mã MockAPI của bạn (ghi ở Bước 1).

## Muốn đổi sang hình khác

Trang của môn học có sẵn 120 hình, cũng nằm trong thư mục `du-lieu/assets/images/products`. Mỗi hình có một đường dẫn mạng theo mẫu dưới đây, đưa vào trường `image` của sản phẩm trên MockAPI là được:

`https://ltttbdd2027.luongvanminh2024.workers.dev/hinh/nike_01.jpg`

Muốn lấy hình khác thì đổi tên file ở cuối.

## Bị lỗi giữa chừng thì làm tiếp từ đâu

| Lỗi ở bước | Mở thư mục | Làm tiếp từ |
|---|---|---|
| 16 đến 18 | [buoc-15](buoc-15) | Bước 16 |
| 19 đến 26 | [buoc-18](buoc-18) | Bước 19 |
| Phần Bài tập | [buoc-26](buoc-26) | Phần Bài tập ở cuối bài |

Xem từng bước ở [trang chính](../README.md#đang-làm-giữa-chừng-thì-bị-lỗi-làm-tiếp-từ-mốc-gần-nhất).
