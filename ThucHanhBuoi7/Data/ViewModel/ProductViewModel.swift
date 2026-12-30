import Observation

@MainActor
@Observable
final class ProductViewModel {
    // nil: đang tải
    private(set) var products: [ProductModel]?

    private let database = DatabaseService.instance

    init() {
        reload()
    }

    func reload() {
        Task { products = await database.products() }
    }

    // id là nil thì thêm mới, ngược lại thì cập nhật
    func save(_ product: ProductModel) {
        Task {
            if product.id == nil {
                await database.insertProduct(product)
            } else {
                await database.updateProduct(product)
            }
            reload()
        }
    }

    func delete(id: Int) {
        Task {
            await database.deleteProduct(id: id)
            reload()
        }
    }
}
