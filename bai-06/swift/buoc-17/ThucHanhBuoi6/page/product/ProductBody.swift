import SwiftUI

struct ItemProductView: View {
    let product: ProductModel
    @Environment(ProductViewModel.self) private var productViewModel

    var body: some View {
        VStack(spacing: 6) {
            AssetImage(name: product.img ?? "")
                .scaledToFit()
                .frame(height: 100)
            Text(product.name ?? "")
                .font(.system(size: 15, weight: .bold))
                .lineLimit(1)
            Text(formatPrice(product.price ?? 0))
                .font(.system(size: 15, weight: .bold))
                .foregroundStyle(.red)
            Button("Add", systemImage: "plus") {
                productViewModel.addToCart(product)
            }
            .buttonStyle(.bordered)
        }
        .padding(8)
        .frame(maxWidth: .infinity)
        .background(.white, in: RoundedRectangle(cornerRadius: 10))
        .overlay {
            RoundedRectangle(cornerRadius: 10)
                .stroke(Color.borderColor, lineWidth: 1.5)
        }
    }
}

#Preview {
    ItemProductView(
        product: ProductModel(
            id: 1,
            name: "Giày chạy bộ nam Nike Free đỏ",
            price: 3290000,
            img: "nike_01.jpg",
            desc: "Giày chạy bộ thân dệt đỏ rực, logo trắng nổi bật, đế mềm uốn theo bàn chân.",
            catId: 1
        )
    )
    .environment(ProductViewModel())
    .frame(width: 180)
}
