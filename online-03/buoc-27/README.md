# Online 3, mốc Bước 27

Làm xong Bước 27: biểu tượng riêng, màn hình khởi động, cấu hình ký và thu gọn bản phát hành.

Nếu ở đây chỉ có file README này thì code chưa được đăng. Nếu đã đăng, bên trong có `Wishlist` và `wishlist-server`. Hãy tải về, mở `Wishlist` bằng Android Studio và chạy `wishlist-server` bằng Terminal.

**Dùng để làm tiếp:** bài của bạn bị lỗi sau Bước 27 thì đưa thư mục này ra chỗ làm bài, chạy thử, rồi làm tiếp từ **Bước 28** trong file hướng dẫn.

**Trước khi mở `Wishlist`:** đổi tên file `keystore.properties.mau` trong thư mục đó thành `keystore.properties`. Thiếu file này thì Sync báo `keystore.properties (No such file or directory)`. Chưa tạo khóa cũng bấm **Run** được. Muốn build bản phát hành thì tạo khóa ở Bước 21, rồi điền đường dẫn và mật khẩu của bạn như Bước 22.

**Chạy server trước:** mở Terminal trong `wishlist-server`, gõ `.\gradlew.bat run` trên Windows hoặc `./gradlew run` trên macOS và Linux. Sau đó chạy ứng dụng, mở **Cài đặt** và bật **Nhận thông báo từ cửa hàng**. Máy ảo gọi được server ngay. Điện thoại thật thì đổi địa chỉ trong `Config.kt` như Bước 16.

[Cách tải về và chạy](../../README.md#tải-code-về-và-chạy) · [Về Online 3](../README.md)
