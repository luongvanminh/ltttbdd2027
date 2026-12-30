import SwiftUI

enum Dest: String, CaseIterable, Identifiable {
    case home = "Home"
    case category = "Category"
    case products = "Products"
    case user = "User"

    var id: Self { self }

    var icon: String {
        switch self {
        case .home: "house"
        case .category: "square.grid.2x2"
        case .products: "bag"
        case .user: "person"
        }
    }
}

struct ContentView: View {
    @SceneStorage("current") private var current = Dest.home
    @State private var profile = sampleProfile
    @State private var showOrders = false

    var body: some View {
        TabView(selection: $current) {
            ForEach(Dest.allCases) { d in
                Tab(d.rawValue, systemImage: d.icon, value: d) {
                    screen(d)
                }
            }
        }
    }

    @ViewBuilder
    private func screen(_ d: Dest) -> some View {
        switch d {
        case .home: HomeScreen(onMenu: { })
        case .category: CategoryScreen()
        case .products: ProductScreen(columns: 2)
        case .user: UserScreen(profile: $profile, showOrders: $showOrders)
        }
    }
}

#Preview {
    ContentView()
}
