# Lập trình trên thiết bị di động: code mẫu và dữ liệu thực hành

Khoa CNTT, HUFLIT. Giảng viên: Ths. Lương Văn Minh.

Kho này chứa code mẫu, hình ảnh và dữ liệu của 10 bài thực hành và 3 buổi online. Mỗi buổi có code **Kotlin** cho Android và code **Swift** cho iPhone.

## Danh sách bài

| Bài | Nội dung | Hình và dữ liệu |
|---|---|---|
| [Bài 1](bai-01) | Android Studio và Kotlin | Không cần |
| [Bài 2](bai-02) | Giao diện với Jetpack Compose | Ảnh sản phẩm mặc định và hai font Inter |
| [Bài 3](bai-03) | Bố cục giao diện và biểu mẫu nhập liệu | Không cần |
| [Bài 4](bai-04) | Danh sách và thanh điều hướng dưới | 2 file JSON, 12 logo, 120 hình sản phẩm |
| [Bài 5](bai-05) | Chuyển màn hình, lưu thông tin tài khoản | Banner, 3 hình đại diện, 12 logo, file `Category.kt` |
| [Bài 6](bai-06) | ViewModel, giỏ hàng | 1 file JSON, 120 hình sản phẩm |
| [Bài 7](bai-07) | Cơ sở dữ liệu SQLite | 120 hình sản phẩm, ảnh mặc định, các file SQL |
| [Bài 8](bai-08) | Cơ sở dữ liệu Room | 120 hình sản phẩm, ảnh mặc định, các file SQL |
| [Bài 9](bai-09) | App bán hàng hoàn chỉnh, giao diện kiểu iOS | 120 hình sản phẩm, 226 hình phụ, ảnh mặc định, các file SQL |
| [Bài 10](bai-10) | Gọi API | File `products.json` để đưa lên MockAPI, 120 hình dùng thêm nếu thích |

Ba buổi học online:

| Buổi | Nội dung | Hình và dữ liệu |
|---|---|---|
| [Online 1](online-01) | Git, GitHub và JSON, ứng dụng Wishlist | Không cần |
| [Online 2](online-02) | Hiệu ứng chuyển động và cử chỉ | 8 hình sản phẩm và các biểu tượng |
| [Online 3](online-03) | Thông báo đẩy, phát hành và theo dõi | Không cần |

Online 1 chỉ có `hoan-chinh`, vì buổi này bạn tự tạo kho Git và tự commit từng bước. Trong Online 3, mỗi thư mục có hai dự án riêng: `Wishlist` (ứng dụng) và `wishlist-server` (server), nên hãy mở `online-03\hoan-chinh\Wishlist`, không mở `online-03\hoan-chinh`. Riêng `buoc-07` chưa có server.

Trong mỗi bài:

- `hoan-chinh`: dự án đã làm xong.
- `buoc-09`, `buoc-13`...: dự án chạy được, đã làm xong tới đúng bước đó. Dùng để làm tiếp khi bài của bạn bị lỗi giữa chừng, hoặc để so sánh. Bài 1 chia theo bài tập nên tên là `bai-tap-11`, `bai-tap-22`.
- `du-lieu`: hình, JSON, SQL hoặc font để đưa vào dự án của bạn.
- `swift`: code cho iPhone, cũng chia thành `buoc-NN` và `hoan-chinh`. Xem phần [Code Swift cho iPhone](#code-swift-cho-iphone).

## Tải code về và chạy

Phần này dành cho code Kotlin. File ZIP của cả kho không kèm code Swift, code đó có file ZIP riêng ở phần [Code Swift cho iPhone](#code-swift-cho-iphone).

1. Bấm [tải toàn bộ kho (file ZIP)](https://github.com/luongvanminh/ltttbdd2027/archive/refs/heads/main.zip). Cách khác: ở đầu trang này bấm nút **Code** màu xanh, chọn **Download ZIP**.
2. Bấm chuột phải vào file vừa tải, chọn **Extract All** và giải nén vào thư mục có đường dẫn ngắn, không dấu, ví dụ `C:\LTDD`. Đừng mở dự án khi còn nằm trong file ZIP.
3. Mở Android Studio, chọn **File**, **Open** (hoặc **Open** ở màn hình chào).
4. Chọn đúng thư mục của dự án, ví dụ `bai-02\hoan-chinh`. Thư mục đúng là thư mục có file `settings.gradle.kts` bên trong. Đừng chọn thư mục `bai-02` hay thư mục lớn ngoài cùng.
5. Nếu được hỏi, bấm **Trust Project**. Chờ Gradle tải thư viện xong, lần đầu cần có mạng và có thể mất vài phút.
6. Chọn máy ảo rồi bấm **Run**.

Cần Android Studio bản **Quail 4 (2026.1.4)** trở lên. Các mốc trong cùng một bài dùng chung một app, nên hãy gỡ app cũ trên máy ảo trước khi chạy mốc khác.

Code mẫu trong `hoan-chinh` và `buoc-NN` đã có sẵn hình bên trong, không cần lấy thêm từ `du-lieu`.

## Code Swift cho iPhone

Phần này dành cho bạn có máy Mac. Bài nộp vẫn làm bằng Kotlin.

| Buổi | Các mốc trong bài | Tải bản hoàn chỉnh |
|---|---|---|
| Bài 1 | [Xem](bai-01/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-01-hoan-chinh.zip) |
| Bài 2 | [Xem](bai-02/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-02-hoan-chinh.zip) |
| Bài 3 | [Xem](bai-03/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-03-hoan-chinh.zip) |
| Bài 4 | [Xem](bai-04/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-04-hoan-chinh.zip) |
| Bài 5 | [Xem](bai-05/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-05-hoan-chinh.zip) |
| Bài 6 | [Xem](bai-06/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-06-hoan-chinh.zip) |
| Bài 7 | [Xem](bai-07/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-07-hoan-chinh.zip) |
| Bài 8 | [Xem](bai-08/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-08-hoan-chinh.zip) |
| Bài 9 | [Xem](bai-09/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-09-hoan-chinh.zip) |
| Bài 10 | [Xem](bai-10/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-bai-10-hoan-chinh.zip) |
| Online 1 | [Xem](online-01/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-online-01-hoan-chinh.zip) |
| Online 2 | [Xem](online-02/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-online-02-hoan-chinh.zip) |
| Online 3 | [Xem](online-03/swift) | [ZIP](https://github.com/luongvanminh/ltttbdd2027/archive/refs/tags/swift-online-03-hoan-chinh.zip) |

1. Bấm **ZIP** ở bảng trên để tải bản hoàn chỉnh. Muốn tải một mốc giữa bài thì bấm **Xem**, rồi bấm **ZIP** ở dòng của mốc đó.
2. Bấm đúp vào file ZIP để giải nén (Safari có thể đã tự giải nén).
3. Mở thư mục vừa giải nén, bấm đúp file có đuôi `.xcodeproj`. Riêng Online 3 thì file này nằm trong thư mục `Wishlist`.
4. Nếu Xcode hỏi thì bấm **Trust and Open**.
5. Chọn một máy ảo iPhone ở thanh trên rồi bấm **Run** (hoặc `Command + R`).

Cần **Xcode 26** trở lên. Chạy trên iPhone thật thì mở **Signing & Capabilities**, chọn **Team** là Apple Account của bạn và đổi **Bundle Identifier** cho khác.

Các mốc trong cùng một bài dùng chung một app, nên hãy xóa app cũ trên máy ảo trước khi chạy mốc khác, nhất là Bài 7, 8, 9.

Code Swift đã được kiểm tra bằng trình biên dịch Swift trên Linux, chưa được chạy thử trong Xcode. Gặp lỗi khi chạy thì báo cho giảng viên.

## Đang làm giữa chừng thì bị lỗi: làm tiếp từ mốc gần nhất

Bạn không phải làm lại từ đầu. Ví dụ đang làm Bài 2, bị lỗi ở Bước 15 mà không sửa được:

1. Chọn mốc gần nhất **trước** bước bị lỗi. Bài 2 có mốc 9, 13, 18, nên chọn `buoc-13`.
2. Tải và giải nén kho như phần trên.
3. Đưa thư mục `bai-02\buoc-13` ra chỗ làm bài của bạn, ví dụ `C:\LTDD`. Giữ lại dự án cũ, đừng ghi đè lên.
4. Mở thư mục đó bằng Android Studio và bấm **Run**, app phải chạy được.
5. Làm tiếp từ **Bước 14** trong file hướng dẫn.

Lỗi xảy ra trước mốc đầu tiên thì xem lại các bước từ đầu bài, hoặc mở mốc đầu tiên để so sánh code.

## Tự làm bài và chỉ cần hình, dữ liệu

1. Tải và giải nén như trên.
2. Mở thư mục của bài, ví dụ `bai-04`, rồi làm theo phần hướng dẫn trong README của bài đó.

Chỉ cần một file thì bấm vào file đó trên GitHub, rồi bấm biểu tượng tải xuống ở góc phải khung nội dung.

## Khi gặp lỗi

| Hiện tượng | Cách xử lý |
|---|---|
| Không thấy nút Run hoặc không có thư mục `app` | Bạn mở nhầm thư mục. Mở lại đúng thư mục có `settings.gradle.kts`. |
| Báo `SDK location not found` | Đóng dự án, mở lại bằng **File**, **Open** để Android Studio tự ghi vị trí SDK. |
| Báo Android Gradle plugin không được hỗ trợ | Cập nhật Android Studio lên bản mới nhất. |
| Bài 7, 8, 9: app dừng ngay khi mở | Trên máy còn app của mốc khác. Gỡ app rồi bấm **Run** lại. |
| Bài 10: `buoc-15`, `buoc-18` báo lỗi mạng | Thay `xxxxxxxx` trong `Network.kt` bằng mã MockAPI của bạn. |
| Online 3: báo `keystore.properties (No such file or directory)` | Trong thư mục `Wishlist`, đổi tên file `keystore.properties.mau` thành `keystore.properties` rồi Sync lại. |
| Online 3: không nhận được thông báo | Chạy `wishlist-server` trước, rồi bật công tắc nhận thông báo trong **Cài đặt** của ứng dụng. |
| Báo thiếu hoặc cần `compileSdk` cao hơn | Vào **Tools**, **SDK Manager** và cài phiên bản Android được nhắc trong thông báo. |
| Hình không hiện | Xem lại hình đã nằm trong `app/src/main/assets` chưa, tên file có đúng chữ hoa, chữ thường không. |

## Nguồn hình

Xem [NGUON-HINH.md](NGUON-HINH.md).
