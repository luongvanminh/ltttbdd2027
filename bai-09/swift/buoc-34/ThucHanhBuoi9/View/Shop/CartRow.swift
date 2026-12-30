import SwiftUI

struct CartRow: View {
    let item: CartItemModel

    var body: some View {
        // Sản phẩm có thể vừa bị admin xóa
        if let product = item.product {
            HStack(spacing: 12) {
                ProductImage(img: product.img, contentMode: .fill)
                    .frame(width: 56, height: 56)
                    .clipShape(RoundedRectangle(cornerRadius: 8))
                VStack(alignment: .leading, spacing: 4) {
                    Text(product.name).font(.headline)
                    Text("$\(product.price) × \(item.quantity) = $\(item.subtotal)")
                        .font(.subheadline)
                        .foregroundStyle(.secondary)
                    if !item.isAvailable {
                        Text("Only \(product.stock) left in stock")
                            .font(.subheadline)
                            .foregroundStyle(.red)
                    }
                    // Số lượng luôn nằm trong khoảng từ 1 đến tồn kho
                    Stepper {
                        Text("\(item.quantity)").font(.headline)
                    } onIncrement: {
                        if item.quantity < product.stock { item.quantity += 1 }
                    } onDecrement: {
                        item.quantity = max(1, min(item.quantity - 1, product.stock))
                    }
                }
            }
        }
    }
}
