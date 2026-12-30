import SwiftData
import SwiftUI

// Phần chọn số lượng và nút thêm vào giỏ ở màn hình chi tiết
struct BuySection: View {
    let product: ProductModel
    let user: UserModel
    @Binding var message: String?
    @Environment(\.modelContext) private var context
    @Query private var items: [CartItemModel]
    @State private var quantityText = "1"

    init(product: ProductModel, user: UserModel, message: Binding<String?>) {
        self.product = product
        self.user = user
        _message = message
        let username = user.username
        _items = Query(filter: #Predicate { $0.user?.username == username })
    }

    var body: some View {
        Section("Quantity") {
            QuantityStepper(text: $quantityText, max: product.stock)
            if let error {
                Text(error).foregroundStyle(.red)
            }
        }
        Section {
            Button("Add to Cart", systemImage: "cart.badge.plus") { add() }
                .frame(maxWidth: .infinity)
                .disabled(error != nil)
        }
    }

    // Số cái của món này đã có trong giỏ
    private var inCart: Int {
        items.first { $0.product == product }?.quantity ?? 0
    }

    // Kiểm tra số lượng muốn mua, nil nếu hợp lệ
    private var error: String? {
        let stock = product.stock
        if stock == 0 { return "Out of stock" }
        guard let quantity = Int(quantityText), quantity >= 1 else {
            return "Quantity must be at least 1"
        }
        if quantity > stock { return "Quantity cannot exceed stock (\(stock))" }
        if quantity + inCart > stock {
            return "You have \(inCart) in cart, you can add at most \(stock - inCart) more"
        }
        return nil
    }

    private func add() {
        guard error == nil, let quantity = Int(quantityText) else { return }
        message = CartStore.add(product, quantity: quantity, for: user, in: context)
        quantityText = "1"
    }
}
