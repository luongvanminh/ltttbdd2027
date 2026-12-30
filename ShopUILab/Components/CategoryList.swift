import SwiftUI

struct CategoryList: View {
    // Gom sản phẩm theo danh mục, ví dụ grouped["Bags"] là các sản phẩm thuộc nhóm Bags
    private let grouped = Dictionary(grouping: sampleProducts, by: \.category)

    var body: some View {
        List {
            ForEach(grouped.keys.sorted(), id: \.self) { category in
                Section(category) {
                    ForEach(grouped[category] ?? []) { p in
                        NavigationLink(value: p) {
                            CategoryRow(p: p)
                        }
                    }
                }
            }
        }
        .listStyle(.plain)
    }
}

struct CategoryRow: View {
    let p: Product

    var body: some View {
        HStack(spacing: 16) {
            ProductImage(p: p, showBadge: false)
                .frame(width: 40, height: 40)
            VStack(alignment: .leading) {
                Text(p.name)
                Text(priceText(p.price))
                    .font(.subheadline)
                    .foregroundStyle(.secondary)
            }
        }
    }
}

#Preview {
    NavigationStack {
        CategoryList()
    }
}
