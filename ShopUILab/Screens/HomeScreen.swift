import SwiftUI

struct HomeScreen: View {
    let onMenu: () -> Void

    var body: some View {
        NavigationStack {
            ScrollView {
                VStack(alignment: .leading, spacing: 16) {
                    FeaturedCarousel()
                    TipsPager()
                    Text("Featured")
                        .font(.headline)
                        .padding(.horizontal)
                    FeaturedRow()
                    ShortcutGrid()
                    PromoSteps()
                        .padding()
                }
            }
            .navigationTitle("Home")
            .toolbar {
                ToolbarItem(placement: .topBarLeading) {
                    Button("Menu", systemImage: "line.3.horizontal", action: onMenu)
                }
            }
            .navigationDestination(for: Product.self) { p in
                ProductDetailScreen(p: p)
            }
        }
    }
}

#Preview {
    HomeScreen(onMenu: { })
}
