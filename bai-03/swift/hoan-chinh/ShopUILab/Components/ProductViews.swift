import SwiftUI

struct ProductListView: View {
    let products: [Product]
    @State private var position = ScrollPosition(edge: .top)
    @State private var showTop = false

    var body: some View {
        ScrollView {
            LazyVStack(spacing: 8) {
                ForEach(products) { p in
                    NavigationLink(value: p) {
                        ProductCard(p: p)
                    }
                    .buttonStyle(.plain)
                }
            }
            .padding()
        }
        .scrollPosition($position)
        .onScrollGeometryChange(for: Bool.self) { geo in
            // Đã cuộn qua khỏi thẻ đầu tiên hay chưa
            geo.contentOffset.y > 100
        } action: { _, isPast in
            showTop = isPast
        }
        .overlay(alignment: .bottomTrailing) {
            if showTop {
                Button("Back to top", systemImage: "chevron.up") {
                    withAnimation { position.scrollTo(edge: .top) }
                }
                .labelStyle(.iconOnly)
                .buttonStyle(.borderedProminent)
                .buttonBorderShape(.circle)
                .padding()
            }
        }
    }
}

struct ProductGridView: View {
    let products: [Product]
    let columns: Int

    var body: some View {
        ScrollView {
            Text("All products")
                .font(.headline)
                .frame(maxWidth: .infinity, alignment: .leading)
                .padding(.horizontal)
            LazyVGrid(
                columns: Array(repeating: GridItem(.flexible(), spacing: 12), count: columns),
                spacing: 12
            ) {
                ForEach(products) { p in
                    NavigationLink(value: p) {
                        ProductImage(p: p)
                            .aspectRatio(1, contentMode: .fit)
                    }
                }
            }
            .padding(.horizontal)
        }
        .contentMargins(.vertical, 16, for: .scrollContent)
    }
}

struct ProductGalleryView: View {
    let products: [Product]

    var body: some View {
        ScrollView {
            HStack(alignment: .top, spacing: 12) {
                ForEach(0..<2, id: \.self) { c in
                    LazyVStack(spacing: 12) {
                        ForEach(column(c)) { p in
                            ProductImage(p: p)
                                .frame(height: 120 + CGFloat(p.id % 3) * 50)
                        }
                    }
                }
            }
            .padding()
        }
    }

    // Cột 0 lấy sản phẩm thứ 0, 2, 4... Cột 1 lấy sản phẩm thứ 1, 3, 5...
    private func column(_ c: Int) -> [Product] {
        products.indices.filter { $0 % 2 == c }.map { products[$0] }
    }
}

#Preview {
    ProductGalleryView(products: sampleProducts)
}
