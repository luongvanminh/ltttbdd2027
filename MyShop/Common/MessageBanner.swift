import SwiftUI

// Nội dung một thông báo: chữ, tên nút và việc cần làm khi bấm nút
struct BannerMessage: Identifiable {
    let id = UUID()
    let text: String
    var actionTitle: String? = nil
    var action: () -> Void = {}
}

struct MessageBanner: View {
    let message: BannerMessage
    let onClose: () -> Void

    var body: some View {
        HStack {
            Text(message.text)
                .font(AppFont.subheadline)
            Spacer()
            if let title = message.actionTitle {
                Button(title) {
                    message.action()
                    onClose()
                }
                .font(AppFont.subheadline.bold())
                .foregroundStyle(.yellow)
            }
        }
        .foregroundStyle(.white)
        .padding(16)
        .background(Color(white: 0.2), in: RoundedRectangle(cornerRadius: AppShape.medium))
        .padding(.horizontal, 12)
        // Tự đóng sau 4 giây. Có thông báo mới thì đếm lại từ đầu
        .task(id: message.id) {
            try? await Task.sleep(for: .seconds(4))
            if !Task.isCancelled { onClose() }
        }
    }
}

#Preview {
    MessageBanner(message: BannerMessage(text: "Đã xóa Áo thun Adidas nữ", actionTitle: "HOÀN TÁC"), onClose: {})
        .appTheme()
}
