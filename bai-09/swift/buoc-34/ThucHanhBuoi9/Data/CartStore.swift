import Foundation
import SwiftData

// Nơi duy nhất thay đổi giỏ hàng
enum CartStore {
    // Giỏ hàng của một người, món thêm trước đứng trước
    static func items(of user: UserModel, in context: ModelContext) -> [CartItemModel] {
        let username = user.username
        let descriptor = FetchDescriptor<CartItemModel>(
            predicate: #Predicate { $0.user?.username == username },
            sortBy: [SortDescriptor(\.addedAt)]
        )
        return (try? context.fetch(descriptor)) ?? []
    }

    // Thêm vào giỏ, trả về câu báo cho người dùng
    static func add(
        _ product: ProductModel, quantity: Int = 1, for user: UserModel, in context: ModelContext
    ) -> String {
        let current = items(of: user, in: context).first { $0.product == product }
        let total = (current?.quantity ?? 0) + quantity
        // Cộng cả số đã có trong giỏ, không cho vượt tồn kho
        guard total <= product.stock else {
            return "Cannot add: only \(product.stock) in stock"
        }
        if let current {
            current.quantity = total    // đã có trong giỏ thì cộng thêm
        } else {
            context.insert(CartItemModel(quantity: quantity, user: user, product: product))
        }
        try? context.save()
        return "Added \(quantity) × \(product.name) to cart"
    }

    static func remove(_ item: CartItemModel, in context: ModelContext) {
        context.delete(item)
        try? context.save()
    }
}
