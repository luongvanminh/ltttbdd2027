import SwiftUI

struct ProductCard: View {
    let product: SampleProduct
    let onAddToCart: () -> Void    // MỚI
    let onDetail: () -> Void       // MỚI

    @Environment(\.colorScheme) private var scheme

    var body: some View {
        let colors = AppColors(scheme)
        VStack(alignment: .leading, spacing: 0) {
            // Nhãn MỚI nằm chồng lên góc trên trái của ảnh
            ProductImage()
                .overlay(alignment: .topLeading) {
                    if product.isNew {
                        Text("MỚI")
                            .font(AppFont.caption.bold())
                            .foregroundStyle(colors.onTertiary)
                            .padding(.horizontal, 8)
                            .padding(.vertical, 2)
                            .background(colors.tertiary, in: Capsule())
                            .padding(8)
                    }
                }

            VStack(alignment: .leading, spacing: 4) {
                Text(product.name)
                    .font(AppFont.headline)
                    .lineLimit(1)
                HStack(spacing: 4) {
                    Text("Giá:")
                    Text(product.price.toVnd())
                        .bold()
                        .foregroundStyle(colors.primary)
                }
                Text(product.stock > 0 ? "Còn \(product.stock) sản phẩm" : "Hết hàng")
                    .font(AppFont.caption)
                    .foregroundStyle(product.stock > 0 ? Color.secondary : colors.error)
            }
            .padding(16)

            Divider()

            // MỚI: hai nút chia đều chiều rộng nhờ maxWidth: .infinity
            HStack(spacing: 8) {
                Button(action: onDetail) {
                    Text("Chi tiết")
                        .frame(maxWidth: .infinity)
                }
                .buttonStyle(.bordered)

                Button(action: onAddToCart) {
                    Text("Thêm vào giỏ")
                        .foregroundStyle(product.stock > 0 ? colors.onPrimary : Color.secondary)
                        .frame(maxWidth: .infinity)
                }
                .buttonStyle(.borderedProminent)
                .disabled(product.stock == 0)    // hết hàng thì vô hiệu
            }
            .lineLimit(1)
            .padding(12)
        }
        .background(.background.secondary)
        .clipShape(RoundedRectangle(cornerRadius: AppShape.medium))
    }
}

#Preview {
    ScrollView {
        VStack(spacing: 12) {
            CategoryChips(categories: sampleCategories)
            ForEach(sampleProducts) { product in
                ProductCard(product: product, onAddToCart: {}, onDetail: {})
            }
        }
        .padding()
    }
    .appTheme()
}
