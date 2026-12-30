import SwiftUI

// Dòng thông báo ngắn ở cuối màn hình, tự ẩn sau 2 giây
struct MessageBanner: View {
    @Binding var message: String?

    var body: some View {
        ZStack {
            if let message {
                Text(message)
                    .font(.subheadline)
                    .foregroundStyle(.white)
                    .padding(.horizontal, 16)
                    .padding(.vertical, 12)
                    .background(.black.opacity(0.8), in: Capsule())
                    .padding(16)
                    .transition(.move(edge: .bottom).combined(with: .opacity))
            }
        }
        .animation(.spring, value: message)
        // Mỗi khi message đổi, việc cũ bị hủy và bắt đầu đếm lại
        .task(id: message) {
            guard message != nil else { return }
            try? await Task.sleep(for: .seconds(2))
            if !Task.isCancelled { message = nil }
        }
    }
}
