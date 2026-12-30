# Online 3. Thông báo đẩy, phát hành và theo dõi

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [buoc-07](buoc-07) | Làm xong Bước 7: hẹn giờ nhắc việc và hiện thông báo trên máy. Chưa có server |
| [buoc-17](buoc-17) | Làm xong Bước 17: server gửi tin và ứng dụng nhận thông báo đẩy qua WebSocket |
| [buoc-27](buoc-27) | Làm xong Bước 27: biểu tượng riêng, màn hình khởi động, cấu hình ký và thu gọn bản phát hành |
| [buoc-30](buoc-30) | Làm xong Bước 30: server nhận sự kiện và có trang thống kê, ứng dụng giống mốc Bước 27 |
| [hoan-chinh](hoan-chinh) | Bài làm xong toàn bộ, ứng dụng gửi thống kê khi người dùng đồng ý |
| [swift](swift) | Code cho iPhone, mở bằng Xcode trên máy Mac |

Trong mỗi thư mục có tối đa hai dự án, mở riêng từng cái:

- `Wishlist`: ứng dụng Android, mở bằng Android Studio.
- `wishlist-server`: server viết bằng Ktor, chạy bằng Terminal hoặc mở bằng IntelliJ IDEA. Máy cần có JDK 17 trở lên.

Các thư mục trên là phần Kotlin, riêng [swift](swift) là phần Swift.

Cách tải về và chạy: xem [trang chính](../README.md#tải-code-về-và-chạy).

## Bắt đầu bài từ đâu

Bài này làm tiếp ứng dụng Wishlist của buổi Online 1. Chưa có thì dùng [bản hoàn chỉnh của Online 1](../online-01/hoan-chinh), hoặc tải dự án có sẵn trong file hướng dẫn.

## File khóa ký

Từ `buoc-27` trở đi, ứng dụng cần file `keystore.properties` mới Sync được. Kho công khai nên không để khóa và mật khẩu ở đây, chỉ có file mẫu `keystore.properties.mau`. Đổi tên file mẫu thành `keystore.properties` là chạy được bản thường. Không đưa file `keystore.properties` và file khóa `.jks` của bạn lên GitHub.

## Bị lỗi giữa chừng thì làm tiếp từ đâu

| Lỗi ở bước | Mở thư mục | Làm tiếp từ |
|---|---|---|
| 1 đến 7 | [bản hoàn chỉnh của Online 1](../online-01/hoan-chinh) | Bước 1 |
| 8 đến 17 | [buoc-07](buoc-07) | Bước 8 |
| 18 đến 27 | [buoc-17](buoc-17) | Bước 18 |
| 28 đến 30 | [buoc-27](buoc-27) | Bước 28 |
| 31 đến 36 | [buoc-30](buoc-30) | Bước 31 |
| Phần Bài tập | [hoan-chinh](hoan-chinh) | Phần Bài tập ở cuối bài |

Chỉ server bị lỗi ở Bước 8 đến 11 thì so sánh với `wishlist-server` trong [buoc-17](buoc-17). Xem từng bước ở [trang chính](../README.md#đang-làm-giữa-chừng-thì-bị-lỗi-làm-tiếp-từ-mốc-gần-nhất).
