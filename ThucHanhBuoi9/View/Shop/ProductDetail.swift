import SwiftData
import SwiftUI

struct ProductDetail: View {
    let product: ProductModel
    let user: UserModel
    @State private var message: String?

    var body: some View {
        if product.modelContext == nil {
            ContentUnavailableView("Product not found", systemImage: "tray")
        } else {
            List {
                ProductInfo(product: product)
                RatingSection(product: product, user: user)
                BuySection(product: product, user: user, message: $message)
                ProductDescription(product: product)
            }
            .navigationTitle("Product Detail")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar { CartButton(user: user) }
            .overlay(alignment: .bottom) { MessageBanner(message: $message) }
        }
    }
}
