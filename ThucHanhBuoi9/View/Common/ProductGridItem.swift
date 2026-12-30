import SwiftUI

// Một ô sản phẩm trong lưới. Mỗi khu tự đưa các nút của mình vào actions
struct ProductGridItem<Actions: View>: View {
    let product: ProductModel
    @ViewBuilder let actions: Actions

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            // Bấm vào hình thì mở màn hình chi tiết
            NavigationLink(value: product) {
                // Khung vuông, hình tự cắt cho vừa khung
                Color.clear
                    .aspectRatio(1, contentMode: .fit)
                    .overlay { ProductImage(img: product.img, contentMode: .fill) }
                    .clipped()
                    .contentShape(Rectangle())
            }
            .accessibilityLabel(product.name)
            Text(product.name)
                .font(.headline)
                .lineLimit(1)
                .padding(.horizontal, 8)
            Text("$\(product.price) · Stock: \(product.stock)")
                .font(.subheadline)
                .padding(.horizontal, 8)
            HStack(spacing: 16) {
                Spacer()
                actions
            }
            .labelStyle(.iconOnly)
            .buttonStyle(.borderless)
            .padding(8)
        }
        .background(Color(uiColor: .secondarySystemGroupedBackground))
        .clipShape(RoundedRectangle(cornerRadius: 16))
    }
}
