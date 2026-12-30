import Foundation
import SwiftData

// Nơi duy nhất tạo và thay đổi đơn hàng
enum OrderStore {
    // Trả về đơn vừa tạo, nil nếu giỏ trống hoặc có món không đủ hàng
    static func checkout(
        user: UserModel, payment: PaymentMethod, shipping: ShippingMethod, in context: ModelContext
    ) -> OrderModel? {
        let items = CartStore.items(of: user, in: context)
        // Kiểm tra hết các món trước, chưa thay đổi gì
        guard !items.isEmpty, items.allSatisfy({ $0.isAvailable }) else { return nil }

        let order = OrderModel(
            number: nextNumber(in: context),
            user: user,
            payment: payment,
            shipping: shipping,
            subtotal: items.reduce(0) { $0 + $1.subtotal }
        )
        context.insert(order)
        var soldOut: [ProductModel] = []      // các món vừa được mua hết
        for item in items {
            guard let product = item.product else { continue }
            context.insert(OrderItemModel(
                productName: product.name, price: product.price,
                quantity: item.quantity, order: order
            ))
            product.stock -= item.quantity    // trừ kho
            if product.stock == 0 { soldOut.append(product) }
            context.delete(item)              // bỏ khỏi giỏ
        }
        do {
            try context.save()    // ghi tất cả một lần
            Notifier.orderPlaced(order)
            soldOut.forEach { Notifier.soldOut($0) }
            return order
        } catch {
            context.rollback()    // có lỗi thì trả lại như cũ
            return nil
        }
    }

    // Xóa mềm: đơn vẫn còn trong database, chỉ không hiện với người mua
    static func hide(_ order: OrderModel, in context: ModelContext) {
        order.deletedByUser = true
        try? context.save()
        Notifier.orderDeleted(order)
    }

    // Mã đơn kế tiếp: lớn hơn mã lớn nhất 1 đơn vị
    private static func nextNumber(in context: ModelContext) -> Int {
        var descriptor = FetchDescriptor<OrderModel>(
            sortBy: [SortDescriptor(\.number, order: .reverse)]
        )
        descriptor.fetchLimit = 1
        let last = try? context.fetch(descriptor).first
        return (last?.number ?? 0) + 1
    }
}
