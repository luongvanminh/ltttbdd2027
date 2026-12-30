import SwiftUI

struct AppRoot: View {
    @Environment(AuthViewModel.self) private var authViewModel

    var body: some View {
        if authViewModel.user == nil {
            LoginScreen()
        } else {
            MainPage()
        }
    }
}
