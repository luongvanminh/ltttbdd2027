import SwiftUI

struct ProductDetailScreen: View {
    let p: Product
    @State private var qty = 1
    @State private var showAdded = false

    var body: some View {
        DetailBody {
            ProductGallery(p: p)
        } info: {
            info
        }
        .navigationTitle(p.name)
        .navigationBarTitleDisplayMode(.inline)
        .toolbar(.hidden, for: .tabBar)
        .safeAreaInset(edge: .bottom) {
            buyBar
        }
        .alert("Added \(qty) x \(p.name)", isPresented: $showAdded) {
            Button("OK") { }
        }
    }

    private var info: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text(priceText(p.price))
                .font(.title2)
            Text("\(p.category)  ·  \(ratingText(p.rating))")
            ProductTags()
            ProductSpecs()
            Text("A short description of \(p.name). Replace it with real text later.")
                .padding(12)
                .background(Color(.secondarySystemBackground), in: RoundedRectangle(cornerRadius: 12))
        }
        .frame(maxWidth: .infinity, alignment: .leading)
    }

    private var buyBar: some View {
        HStack(spacing: 16) {
            Stepper("Quantity: \(qty)", value: $qty, in: 1...99)
            Button("Add to cart") { showAdded = true }
                .buttonStyle(.borderedProminent)
        }
        .padding()
        .background(.bar)
    }
}

#Preview {
    NavigationStack {
        ProductDetailScreen(p: sampleProducts[0])
    }
}
