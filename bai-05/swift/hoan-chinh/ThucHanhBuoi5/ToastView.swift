import SwiftUI

// Dòng thông báo nhỏ, tự biến mất sau 2 giây (iPhone không có sẵn Toast)
struct ToastView: View {
    @Binding var message: String?    // nil: không hiện gì

    var body: some View {
        if let text = message {
            Text(text)
                .font(.subheadline)
                .foregroundStyle(.white)
                .padding(12)
                .background(Color(white: 0.2), in: Capsule())
                .padding(.bottom, 90)
                .task(id: text) {
                    try? await Task.sleep(for: .seconds(2))
                    // Có thông báo khác thay vào thì không xóa thông báo đó
                    if !Task.isCancelled { message = nil }
                }
        }
    }
}

#Preview {
    ToastView(message: .constant("Account saved"))
}
