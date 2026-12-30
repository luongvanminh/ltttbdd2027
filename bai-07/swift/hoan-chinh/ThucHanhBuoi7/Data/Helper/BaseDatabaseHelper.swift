// Danh sách công việc với database, chưa ghi cách làm
nonisolated protocol BaseDatabaseHelper: Sendable {
    // Category
    func insertCategory(_ category: CategoryModel) async
    func categories() async -> [CategoryModel]
    func category(id: Int) async -> CategoryModel?
    func updateCategory(_ category: CategoryModel) async
    func deleteCategory(id: Int) async

    // Product
    func insertProduct(_ product: ProductModel) async
    func products() async -> [ProductModel]
    func product(id: Int) async -> ProductModel?
    func updateProduct(_ product: ProductModel) async
    func deleteProduct(id: Int) async

    // User, trả về nil nếu không thành công
    func register(username: String, password: String) async -> UserModel?
    func login(username: String, password: String) async -> UserModel?
}
