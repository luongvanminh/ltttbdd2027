import SwiftUI

struct ListScreen: View {
    let onOpenPhoto: (Int) -> Void
    let onOpenOutfit: () -> Void
    @Environment(ShopModel.self) private var shop
    @State private var showGuide = false

    var body: some View {
        List {
            ForEach(shop.products) { product in
                LikeCard(
                    product: product,
                    liked: shop.likedIds.contains(product.id),
                    onOpen: { onOpenPhoto(product.id) },
                    onLike: { shop.like(product.id) },
                    onToggleLike: { shop.toggleLike(product.id) },
                    onRemove: { remove(product) }
                )
                .listRowSeparator(.hidden)
                // Vuốt hết sang trái thì xóa luôn, vuốt một đoạn thì hiện nút Xóa
                .swipeActions(edge: .trailing, allowsFullSwipe: true) {
                    Button("Xóa", systemImage: "trash", role: .destructive) {
                        remove(product)
                    }
                }
            }
        }
        .listStyle(.plain)
        .refreshable { await shop.refresh() }
        .safeAreaInset(edge: .bottom) {
            if let removed = shop.lastRemoved {
                UndoBar(name: removed.product.name) {
                    withAnimation { shop.undoRemove() }
                }
                // Sản phẩm khác bị xóa thì tính giờ lại từ đầu
                .task(id: removed.product.id) {
                    try? await Task.sleep(for: .seconds(6))
                    if !Task.isCancelled {
                        withAnimation { shop.forgetRemoved() }
                    }
                }
                .transition(.move(edge: .bottom).combined(with: .opacity))
            }
        }
        .gesture(TwoFingerSwipeUp { withAnimation { showGuide = true } })
        // Bảng cử chỉ trượt lên từ cạnh dưới, chạm vào bảng để đóng
        .overlay(alignment: .bottom) {
            if showGuide {
                Button {
                    withAnimation { showGuide = false }
                } label: {
                    Text("Nhấn đúp: thích\nNhấn giữ: mở menu\nVuốt sang trái: xóa\nKéo xuống: tải lại")
                        .multilineTextAlignment(.leading)
                        .padding()
                        .background(.regularMaterial, in: RoundedRectangle(cornerRadius: 16))
                }
                .buttonStyle(.plain)
                .padding()
                .transition(.move(edge: .bottom))
            }
        }
        .navigationTitle("Cửa hàng thể thao")
        .navigationBarTitleDisplayMode(.inline)
        .toolbar {
            ToolbarItemGroup(placement: .topBarTrailing) {
                Button("Bảng cử chỉ", systemImage: "questionmark.circle") {
                    withAnimation { showGuide.toggle() }
                }
                Button("Phối đồ", systemImage: "tshirt", action: onOpenOutfit)
            }
        }
    }

    private func remove(_ product: Product) {
        withAnimation { shop.remove(product.id) }
    }
}

#Preview {
    ListScreen(onOpenPhoto: { _ in }, onOpenOutfit: {})
        .environment(ShopModel())
}
