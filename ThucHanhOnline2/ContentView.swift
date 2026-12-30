import SwiftUI

// Các màn hình mở thêm được. photo mang theo mã sản phẩm
enum Route: Hashable {
    case photo(Int)
}

struct ContentView: View {
    @State private var path: [Route] = []
    @State private var shop = ShopModel()

    var body: some View {
        NavigationStack(path: $path) {
            ListScreen(onOpenPhoto: { path.append(.photo($0)) })
                .navigationDestination(for: Route.self) { route in
                    switch route {
                    case .photo(let id): PhotoScreen(productId: id)
                    }
                }
        }
        .environment(shop)
    }
}

#Preview {
    ContentView()
}
