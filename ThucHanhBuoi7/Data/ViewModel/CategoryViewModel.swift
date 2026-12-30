import Observation

@MainActor
@Observable
final class CategoryViewModel {
    // nil: đang tải
    private(set) var categories: [CategoryModel]?

    private let database = DatabaseService.instance

    init() {
        reload()
    }

    func reload() {
        Task { categories = await database.categories() }
    }

    // id là nil thì thêm mới, ngược lại thì cập nhật
    func save(_ category: CategoryModel) {
        Task {
            if category.id == nil {
                await database.insertCategory(category)
            } else {
                await database.updateCategory(category)
            }
            reload()
        }
    }

    func delete(id: Int) {
        Task {
            await database.deleteCategory(id: id)
            reload()
        }
    }
}
