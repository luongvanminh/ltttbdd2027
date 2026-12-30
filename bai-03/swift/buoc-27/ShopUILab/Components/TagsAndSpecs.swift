import SwiftUI

struct ProductTags: View {
    private let tags = ["New", "Sale", "Free ship", "Top rated"]

    var body: some View {
        FlowLayout(spacing: 8) {
            ForEach(tags, id: \.self) { tag in
                Text(tag)
                    .font(.subheadline)
                    .padding(.horizontal, 12)
                    .padding(.vertical, 6)
                    .overlay {
                        Capsule().stroke(.secondary)
                    }
            }
        }
    }
}

struct ProductSpecs: View {
    private let specs = ["Brand: ShopUI", "Color: Blue", "Size: M", "Origin: VN"]
    private let rows = [GridItem(.fixed(24), spacing: 4), GridItem(.fixed(24))]

    var body: some View {
        LazyHGrid(rows: rows, alignment: .top, spacing: 24) {
            ForEach(specs, id: \.self) { spec in
                Text(spec)
                    .frame(maxWidth: .infinity, alignment: .leading)
            }
        }
        .frame(height: 52)
    }
}

#Preview {
    VStack(alignment: .leading, spacing: 12) {
        ProductTags()
        ProductSpecs()
    }
    .frame(width: 260)
}
