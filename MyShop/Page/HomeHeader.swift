import SwiftUI

struct HomeHeader: View {
    let userName: String
    let cartCount: Int             // MỚI
    let onCartTap: () -> Void      // MỚI

    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        HStack(spacing: 12) {
            // ZStack xếp chồng: vòng tròn nền và chữ cái đầu
            ZStack {
                Circle().fill(colors.primary)
                Text(userName.isEmpty ? "?" : userName.prefix(1).uppercased())
                    .font(AppFont.headline)
                    .foregroundStyle(colors.onPrimary)
            }
            .frame(width: 48, height: 48)

            VStack(alignment: .leading) {
                Text("Xin chào, \(userName)!")
                    .font(AppFont.headline)
                Text("Home page")
                    .font(AppFont.subheadline)
                    .foregroundStyle(.secondary)
            }

            Spacer()    // chiếm hết chỗ còn lại, đẩy phần sau về mép phải

            // MỚI: biểu tượng giỏ hàng, số nằm chồng ở góc trên phải
            Button(action: onCartTap) {
                Image(systemName: "cart.fill")
                    .font(.title3)
                    .foregroundStyle(Color.primary)
                    .padding(10)
                    .overlay(alignment: .topTrailing) {
                        if cartCount > 0 {
                            Text(cartCount > 99 ? "99+" : "\(cartCount)")
                                .font(.caption2.bold())
                                .foregroundStyle(.white)
                                .padding(.horizontal, 5)
                                .background(.red, in: Capsule())
                        }
                    }
            }
            .accessibilityLabel("Giỏ hàng")
        }
    }
}

#Preview {
    HomeHeader(userName: "Minh", cartCount: 3, onCartTap: {})
        .padding()
        .appTheme()
}
