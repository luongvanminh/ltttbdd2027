import SwiftUI

struct FeaturedRow: View {
    var body: some View {
        ScrollView(.horizontal) {
            LazyHStack(spacing: 12) {
                ForEach(sampleProducts.prefix(10)) { p in
                    NavigationLink(value: p) {
                        ProductImage(p: p)
                            .frame(width: 140, height: 140)
                    }
                }
            }
        }
        .contentMargins(.horizontal, 16, for: .scrollContent)
        .scrollIndicators(.hidden)
        .frame(height: 140)
    }
}

struct ShortcutGrid: View {
    private let rows = [GridItem(.fixed(40), spacing: 8), GridItem(.fixed(40))]

    var body: some View {
        ScrollView(.horizontal) {
            LazyHGrid(rows: rows, alignment: .top, spacing: 8) {
                ForEach(categories, id: \.self) { c in
                    Button(c) { }
                        .buttonStyle(.bordered)
                }
            }
        }
        .contentMargins(.horizontal, 16, for: .scrollContent)
        .scrollIndicators(.hidden)
        .frame(height: 88)
    }
}

#Preview {
    NavigationStack {
        VStack(spacing: 16) {
            FeaturedRow()
            ShortcutGrid()
        }
    }
}
