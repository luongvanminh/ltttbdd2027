import Foundation
import SwiftData

// Đơn hàng đã đặt. Thông tin giao hàng được ghi lại tại thời điểm mua,
// sau này đổi hồ sơ cũng không ảnh hưởng đơn cũ
@Model
final class OrderModel {
    @Attribute(.unique) var number: Int      // mã đơn: 1, 2, 3...
    var createdAt: Date
    var receiverName: String
    var phone: String
    var address: String
    var payment: String
    var shipping: String
    var shippingFee: Int
    var subtotal: Int
    var deletedByUser = false                // xóa mềm: người dùng đã xóa
    var user: UserModel?

    @Relationship(deleteRule: .cascade, inverse: \OrderItemModel.order)
    var items: [OrderItemModel] = []

    init(
        number: Int, user: UserModel, payment: PaymentMethod, shipping: ShippingMethod, subtotal: Int
    ) {
        self.number = number
        self.createdAt = .now
        self.receiverName = user.fullName
        self.phone = user.phone
        self.address = user.address
        self.payment = payment.rawValue
        self.shipping = shipping.rawValue
        self.shippingFee = shipping.fee
        self.subtotal = subtotal
        self.user = user
    }

    var total: Int { subtotal + shippingFee }

    // SwiftData không giữ thứ tự của danh sách nên phải tự xếp
    var sortedItems: [OrderItemModel] { items.sorted { $0.productName < $1.productName } }
}
