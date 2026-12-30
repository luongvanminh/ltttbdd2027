import SwiftUI

extension Color {
    // Viết màu bằng mã 6 ký tự, ví dụ Color(hex: 0x3333B2)
    init(hex: UInt32) {
        self.init(
            red: Double((hex >> 16) & 0xFF) / 255,
            green: Double((hex >> 8) & 0xFF) / 255,
            blue: Double(hex & 0xFF) / 255
        )
    }
}

struct AppColors {
    let primary: Color        // màu chính: nút, giá, tiêu đề
    let onPrimary: Color      // chữ nằm trên màu chính
    let tertiary: Color       // màu nhấn: nhãn MỚI, nút Thanh toán
    let onTertiary: Color     // chữ nằm trên màu nhấn
    let error: Color          // báo lỗi, hết hàng
    let container: Color      // nền nhạt

    init(_ scheme: ColorScheme) {
        let isDark = scheme == .dark
        primary = Color(hex: isDark ? 0xBFC2FF : 0x3333B2)
        onPrimary = Color(hex: isDark ? 0x00006E : 0xFFFFFF)
        tertiary = Color(hex: isDark ? 0xFFB95C : 0x8B5000)
        onTertiary = Color(hex: isDark ? 0x4A2800 : 0xFFFFFF)
        error = Color(hex: isDark ? 0xFFB4AB : 0xBA1A1A)
        container = primary.opacity(0.15)
    }
}
