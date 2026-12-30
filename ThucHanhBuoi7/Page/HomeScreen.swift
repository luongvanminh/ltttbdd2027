import SwiftUI

struct HomeScreen: View {
    @Environment(AuthViewModel.self) private var authViewModel

    var body: some View {
        VStack(spacing: 16) {
            Text("Home page")
                .font(.system(size: 32))
                .foregroundStyle(Color(red: 0.04, green: 0.03, blue: 0.91))
            Text("Hello, \(authViewModel.user?.username ?? "")")
                .font(.headline)
            Button("Logout", systemImage: "rectangle.portrait.and.arrow.right") {
                authViewModel.logout()
            }
            .buttonStyle(.bordered)
        }
    }
}

#Preview {
    HomeScreen()
        .environment(AuthViewModel())
}
