import SwiftUI

struct ContentView: View {
    var body: some View {
        WishlistRoot()
            .task { await Notifications.askPermission() }
    }
}

#Preview {
    ContentView()
}
