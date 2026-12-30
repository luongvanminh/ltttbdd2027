import SwiftUI

struct HomeScreen: View {
    var body: some View {
        ScreenTitle(text: "Home page")
            .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

#Preview {
    HomeScreen()
}
