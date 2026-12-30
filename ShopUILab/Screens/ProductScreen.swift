import SwiftUI

struct ProductScreen: View {
    let columns: Int
    @State private var tab = 0
    @State private var selected: Set<String> = []
    @State private var showFilter = false

    private let tabs = ["List", "Grid", "Gallery"]

    private var products: [Product] {
        sampleProducts.filter { selected.isEmpty || selected.contains($0.category) }
    }

    var body: some View {
        NavigationStack {
            VStack(spacing: 0) {
                Picker("View", selection: $tab.animation()) {
                    ForEach(tabs.indices, id: \.self) { i in
                        Text(tabs[i]).tag(i)
                    }
                }
                .pickerStyle(.segmented)
                .padding(.horizontal)

                TabView(selection: $tab) {
                    ProductListView(products: products).tag(0)
                    ProductGridView(products: products, columns: columns).tag(1)
                    ProductGalleryView(products: products).tag(2)
                }
                .tabViewStyle(.page(indexDisplayMode: .never))
            }
            .navigationTitle("Products")
            .navigationBarTitleDisplayMode(.inline)
            .navigationDestination(for: Product.self) { p in
                ProductDetailScreen(p: p)
            }
            .toolbar {
                Button("Filter", systemImage: "line.3.horizontal.decrease") {
                    showFilter = true
                }
            }
            .sheet(isPresented: $showFilter) {
                FilterSheet(selected: $selected)
                    .presentationDetents([.medium])
            }
        }
    }
}

struct FilterSheet: View {
    @Binding var selected: Set<String>
    @Environment(\.dismiss) private var dismiss

    var body: some View {
        VStack(alignment: .leading, spacing: 16) {
            Text("Filter by category")
                .font(.headline)
            CategoryChips(selected: $selected)
            HStack {
                Spacer()
                Button("Apply") { dismiss() }
                    .buttonStyle(.borderedProminent)
            }
            Spacer()
        }
        .padding(24)
    }
}

#Preview {
    ProductScreen(columns: 2)
}
