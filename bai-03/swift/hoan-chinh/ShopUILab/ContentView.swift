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
    @State private var showOnboarding = true
    @State private var menuOpen = false
    @State private var width: CGFloat = 0

    var body: some View {
        if showOnboarding {
            OnboardingScreen { showOnboarding = false }
        } else {
            mainTabs
                .overlay {
                    SideMenu(isOpen: $menuOpen) { menu }
                }
        }
    }

    private var mainTabs: some View {
        TabView(selection: $current) {
            ForEach(Dest.allCases) { d in
                Tab(d.rawValue, systemImage: d.icon, value: d) {
                    screen(d)
                }
            }
        }
        .tabViewStyle(.sidebarAdaptable)
        .onGeometryChange(for: CGFloat.self) { geo in
            geo.size.width
        } action: { newWidth in
            width = newWidth
        }
    }

    @ViewBuilder
    private var menu: some View {
        Text("ShopUI Lab")
            .font(.title2)
        Button("My Orders") {
            menuOpen = false
            current = .user
            showOrders = true
        }
        Button("About") { menuOpen = false }
    }

    @ViewBuilder
    private func screen(_ d: Dest) -> some View {
        switch d {
        case .home: HomeScreen(onMenu: { menuOpen = true })
        case .category: CategoryScreen()
        case .products: ProductScreen(columns: gridColumns(for: width))
        case .user: UserScreen(profile: $profile, showOrders: $showOrders)
        }
    }
}

#Preview {
    ContentView()
}
