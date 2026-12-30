import SwiftUI

extension Color {
    static let mainColor = Color(red: 11 / 255, green: 7 / 255, blue: 233 / 255)    // 0xFF0B07E9
    static let itemBackground = Color(red: 139 / 255, green: 171 / 255, blue: 231 / 255)    // 0xFF8BABE7
}

// Dòng tiêu đề dùng chung cho các màn hình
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
