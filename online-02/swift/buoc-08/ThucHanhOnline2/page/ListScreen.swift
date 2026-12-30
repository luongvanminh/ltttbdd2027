import SwiftUI

struct ListScreen: View {
    let onOpenPhoto: (Int) -> Void
    @Environment(ShopModel.self) private var shop

    var body: some View {
        List {
            ForEach(shop.products) { product in
                LikeCard(
                    product: product,
                    liked: shop.likedIds.contains(product.id),
                    onOpen: { onOpenPhoto(product.id) },
                    onLike: { shop.like(product.id) },
                    onToggleLike: { shop.toggleLike(product.id) }
                )
                .listRowSeparator(.hidden)
            }
        }
        .listStyle(.plain)
        .navigationTitle("Cửa hàng thể thao")
        .navigationBarTitleDisplayMode(.inline)
    }
}

#Preview {
    ListScreen(onOpenPhoto: { _ in })
        .environment(ShopModel())
}
