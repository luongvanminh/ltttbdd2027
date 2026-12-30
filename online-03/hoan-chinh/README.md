# Online 3, bản hoàn chỉnh

Bài làm xong toàn bộ: nhắc việc mỗi ngày, nhận thông báo đẩy, bản phát hành đã thu gọn, gửi thống kê khi người dùng đồng ý.

Nếu ở đây chỉ có file README này thì code chưa được đăng. Nếu đã đăng, bên trong có `Wishlist` và `wishlist-server`. Hãy tải về, mở `Wishlist` bằng Android Studio và chạy `wishlist-server` bằng Terminal.

**Trước khi mở `Wishlist`:** đổi tên file `keystore.properties.mau` trong thư mục đó thành `keystore.properties`. Thiếu file này thì Sync báo `keystore.properties (No such file or directory)`. Chưa tạo khóa cũng bấm **Run** được. Muốn build bản phát hành thì tạo khóa ở Bước 21, rồi điền đường dẫn và mật khẩu của bạn như Bước 22.

**Chạy server trước:** mở Terminal trong `wishlist-server`, gõ `.\gradlew.bat run` trên Windows hoặc `./gradlew run` trên macOS và Linux. Sau đó chạy ứng dụng, mở **Cài đặt** và bật **Nhận thông báo từ cửa hàng**. Máy ảo gọi được server ngay. Điện thoại thật thì đổi địa chỉ trong `Config.kt` như Bước 16.

**Xem thống kê:** bật công tắc **Chia sẻ thống kê ẩn danh** trong ứng dụng, thêm vài món, chờ khoảng 15 phút rồi mở `http://localhost:8080/stats` trên máy tính.

[Cách tải về và chạy](../../README.md#tải-code-về-và-chạy) · [Về Online 3](../README.md)
