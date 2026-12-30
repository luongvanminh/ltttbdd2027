// Danh sách công việc với database, chưa ghi cách làm
nonisolated protocol BaseDatabaseHelper: Sendable {
    // Category
    func insertCategory(_ category: CategoryModel) async
    func categories() async -> [CategoryModel]
    func category(id: Int) async -> CategoryModel?
    func updateCategory(_ category: CategoryModel) async
    func deleteCategory(id: Int) async
}
