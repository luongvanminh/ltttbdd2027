import Observation

@Observable
final class ProductViewModel {
    // Chỉ ViewModel được sửa cart, giao diện chỉ được đọc
    private(set) var cart: [ProductModel] = []

    func addToCart(_ product: ProductModel) {
        cart.append(product)
    }

    func removeFromCart(at index: Int) {
        cart.remove(at: index)
    }
}
