# Online 1. Git, GitHub và JSON

[Về trang chính](../README.md)

| Thư mục | Bên trong có gì |
|---|---|
| [hoan-chinh](hoan-chinh) | Ứng dụng Wishlist làm xong Bước 33 |
| [swift](swift) | Code cho iPhone, mở bằng Xcode trên máy Mac |

Buổi này luyện Git, nên kho không có các mốc giữa bài. Bạn tự tạo kho của mình, tự commit và tự tạo pull request theo từng bước trong file hướng dẫn. Code ở đây chỉ dùng để so sánh khi code của bạn bị lỗi.

Các file dưới đây là phần Kotlin, phần Swift nằm trong thư mục [swift](swift).

Cách tải về và chạy: xem [trang chính](../README.md#tải-code-về-và-chạy).

## Bị lỗi thì so sánh ở đâu

Các file nằm trong `hoan-chinh/app/src/main/java/com/minhlv/wishlist`:

| Lỗi ở bước | Xem file |
|---|---|
| 13 | `build.gradle.kts` và `app/build.gradle.kts` trong `hoan-chinh` |
| 14 | `Item.kt` |
| 15 | `app/src/main/assets/seed.json` trong `hoan-chinh` |
| 16 | `WishlistStore.kt` |
| 19 | `WishlistViewModel.kt` |
| 20, 21 | `WishlistScreen.kt` |
| 24 | `ItemForm.kt` |
| 29, 30 | `MainActivity.kt`, `WishlistApp.kt` |

Ở Bước 22 và Bước 25, `MainActivity.kt` chưa giống bản này. Hai bước đó cố ý viết khác nhau để tạo xung đột, đến Bước 30 mới ra bản cuối.

Buổi [Online 3](../online-03) làm tiếp ứng dụng này.
