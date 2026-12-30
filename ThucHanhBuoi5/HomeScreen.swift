import SwiftUI

struct HomeScreen: View {
    let account: Account?    // nil: chưa có tài khoản
    let onRegister: () -> Void    // bấm nút Register

    var body: some View {
        VStack(spacing: 16) {
            AssetImage(name: "banner.png")
                .frame(height: 180)
                .accessibilityHidden(true)
            ScreenTitle(text: "Home page")
            if let account {
                Text("Hello, \(account.fullName)")
            } else {
                Text("You have not registered yet")
                Button("Register", action: onRegister)
                    .buttonStyle(.borderedProminent)
            }
            Spacer()
        }
    }
}

#Preview {
    HomeScreen(account: nil, onRegister: {})
}
