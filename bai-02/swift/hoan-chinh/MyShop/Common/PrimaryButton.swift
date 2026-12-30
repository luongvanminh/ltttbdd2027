import SwiftUI

struct PrimaryButton: View {
    let title: String
    var fullWidth = false            // true: nút rộng hết chỗ
    let action: () -> Void

    @Environment(\.colorScheme) private var scheme

    var body: some View {
        Button(action: action) {
            Text(title)
                .foregroundStyle(AppColors(scheme).onPrimary)
                .padding(.horizontal, 12)
                .frame(maxWidth: fullWidth ? .infinity : nil)
        }
        .buttonStyle(.borderedProminent)
    }
}

#Preview {
    PrimaryButton(title: "Mua ngay") {}
        .padding()
        .appTheme()
}
