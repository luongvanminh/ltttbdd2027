import SwiftUI

struct HomeHeader: View {
    let userName: String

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
        }
    }
}

#Preview {
    HomeHeader(userName: "Minh")
        .padding()
        .appTheme()
}
