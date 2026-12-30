import SwiftUI

struct StyleDemo: View {
    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        VStack(alignment: .leading, spacing: 12) {
            // 1. Tùy biến một nút: đổi tint của riêng nút đó, màu vẫn lấy từ theme
            Button {} label: {
                Text("Thanh toán")
                    .foregroundStyle(colors.onTertiary)
                    .padding(.horizontal, 12)
            }
            .buttonStyle(.borderedProminent)
            .tint(colors.tertiary)

            // 2. Đổi kiểu cho cả một vùng: mọi thứ trong VStack đều theo
            VStack(alignment: .leading, spacing: 8) {
                Text("Chữ và nút trong vùng này đổi theo")
                Button("Xóa") {}
                    .buttonStyle(.bordered)
            }
            .font(AppFont.subheadline)
            .tint(colors.error)
            .padding(16)
            .background(colors.container)

            // 3. View bao ngoài, dùng lại ở mọi màn hình
            PrimaryButton(title: "Mua ngay") {}
        }
    }
}

#Preview {
    StyleDemo()
        .padding()
        .appTheme()
}
