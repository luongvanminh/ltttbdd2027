import SwiftUI

extension Color {
    // Số màu kiểu 0xRRGGBB, mỗi hai chữ số là lượng đỏ, xanh lá, xanh dương
    init(hex: UInt32) {
        self.init(
            red: Double((hex >> 16) & 0xFF) / 255,
            green: Double((hex >> 8) & 0xFF) / 255,
            blue: Double(hex & 0xFF) / 255
        )
    }

    static let mainColor = Color(hex: 0x0B07E9)
}

// Dòng tiêu đề dùng chung cho ba màn hình
struct ScreenTitle: View {
    let text: String

    var body: some View {
        Text(text)
            .font(.system(size: 32))
            .foregroundStyle(Color.mainColor)
    }
}

#Preview {
    ScreenTitle(text: "Home page")
}
