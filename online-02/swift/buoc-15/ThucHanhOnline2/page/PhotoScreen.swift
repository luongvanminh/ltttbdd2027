import SwiftUI

struct PhotoScreen: View {
    let productId: Int

    var body: some View {
        // Lấy từ danh sách gốc, nên sản phẩm bị xóa khỏi danh sách vẫn xem được
        if let product = sampleProducts.first(where: { $0.id == productId }) {
            ZStack {
                ZoomImage(image: product.image, label: product.name)
                DetailSheet(product: product)
            }
            .navigationTitle(product.name)
            .navigationBarTitleDisplayMode(.inline)
        }
    }
}

#Preview {
    NavigationStack {
        PhotoScreen(productId: 1)
    }
}
