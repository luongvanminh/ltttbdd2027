import SwiftUI

struct ProductCart: View {
    var body: some View {
        VStack(spacing: 0) {
            Text("Danh sách hàng hóa đã chọn")
                .font(.system(size: 24))
                .foregroundStyle(Color.cartTitleColor)
            CartList()
        }
    }
}

// Chỉ phần danh sách đọc cart
struct CartList: View {
    @Environment(ProductViewModel.self) private var productViewModel

    var body: some View {
        ScrollView {
            LazyVStack(spacing: 10) {
                // Một sản phẩm có thể có nhiều dòng, nên dùng số thứ tự làm id
                ForEach(Array(productViewModel.cart.enumerated()), id: \.offset) { index, product in
                    ItemCartView(product: product) {
                        productViewModel.removeFromCart(at: index)
                    }
                }
            }
        }
    }
}

struct ItemCartView: View {
    let product: ProductModel
    let onDelete: () -> Void

    var body: some View {
        HStack(spacing: 15) {
            AssetImage(name: product.img ?? "")
                .scaledToFill()
                .frame(width: 80, height: 80)
                .clipShape(RoundedRectangle(cornerRadius: 12))

            VStack(alignment: .leading, spacing: 4) {
                Text(product.name ?? "")
                    .font(.system(size: 18, weight: .bold))
                Text(formatPrice(product.price ?? 0))
                    .font(.system(size: 15))
                    .foregroundStyle(.red)
                Text(product.desc ?? "")
                    .font(.system(size: 13))
                    .foregroundStyle(.gray)
                    .lineLimit(3)
            }
            .frame(maxWidth: .infinity, alignment: .leading)

            Button("Delete", systemImage: "trash", role: .destructive, action: onDelete)
                .labelStyle(.iconOnly)
                .foregroundStyle(.red)
        }
        .padding(15)
        .background(Color(white: 0.93))
    }
}

#Preview {
    ProductCart()
        .environment(ProductViewModel())
}
