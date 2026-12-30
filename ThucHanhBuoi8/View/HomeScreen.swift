import SwiftUI

struct HomeScreen: View {
    @Environment(AuthViewModel.self) private var auth

    var body: some View {
        VStack(spacing: 16) {
            Text("Home page")
                .font(.system(size: 32))
                .foregroundStyle(Color(red: 11 / 255, green: 7 / 255, blue: 233 / 255))
            Text("Hello, \(auth.username ?? "")")
                .font(.title3)
            Button("Logout", systemImage: "rectangle.portrait.and.arrow.right") { auth.logout() }
                .buttonStyle(.bordered)
        }
    }
}

#Preview {
    HomeScreen()
        .environment(AuthViewModel())
}
