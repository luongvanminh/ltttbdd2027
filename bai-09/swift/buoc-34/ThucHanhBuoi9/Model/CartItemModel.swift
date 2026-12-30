import Foundation
import SwiftData

// Một dòng trong giỏ hàng: ai mua, mua món nào, mấy cái
@Model
final class CartItemModel {
    var quantity: Int
    var addedAt: Date
    var user: UserModel?
    var product: ProductModel?

    init(quantity: Int, user: UserModel, product: ProductModel) {
        self.quantity = quantity
        self.addedAt = .now
        self.user = user
        self.product = product
    }

    var subtotal: Int { (product?.price ?? 0) * quantity }

    // Còn đủ hàng để mua không
    var isAvailable: Bool { quantity <= (product?.stock ?? 0) }
}
