import SwiftUI

// Màu tạm, lấy từ màu có sẵn của iPhone. Bước 15 sẽ thay bằng màu riêng
struct AppColors {
    let primary: Color        // màu chính: nút, giá, tiêu đề
    let onPrimary: Color      // chữ nằm trên màu chính
    let tertiary: Color       // màu nhấn: nhãn MỚI, nút Thanh toán
    let onTertiary: Color     // chữ nằm trên màu nhấn
    let error: Color          // báo lỗi, hết hàng
    let container: Color      // nền nhạt

    init(_ scheme: ColorScheme) {
        primary = .blue
        onPrimary = .white
        tertiary = .orange
        onTertiary = .white
        error = .red
        container = .blue.opacity(0.15)
    }
}
