import SwiftUI

// Đặt màu chính và font cho mọi thứ nằm bên trong
struct AppTheme: ViewModifier {
    @Environment(\.colorScheme) private var scheme    // máy đang sáng hay tối

    func body(content: Content) -> some View {
        content
            .tint(AppColors(scheme).primary)
            .font(AppFont.body)
    }
}

extension View {
    // Cách gọi ngắn: HomeScreen().appTheme()
    func appTheme() -> some View {
        modifier(AppTheme())
    }
}
