import Foundation
import SwiftData

// Một món trong đơn hàng. Tên và giá được ghi lại, không nối đến sản phẩm,
// nên admin xóa sản phẩm vẫn còn lịch sử mua
@Model
final class OrderItemModel {
    var productName: String
    var price: Int
    var quantity: Int
    var order: OrderModel?

    init(productName: String, price: Int, quantity: Int, order: OrderModel) {
        self.productName = productName
        self.price = price
        self.quantity = quantity
        self.order = order
    }

    var subtotal: Int { price * quantity }
}
