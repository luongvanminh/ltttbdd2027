import SwiftUI

struct HomeScreen: View {
    var body: some View {
        NavigationStack {
            Text("Welcome to ShopUI Lab")
                .font(.title2)
                .navigationTitle("Home")
        }
    }
}

#Preview {
    HomeScreen()
}
