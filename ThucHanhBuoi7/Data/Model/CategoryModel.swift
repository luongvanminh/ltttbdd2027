nonisolated struct CategoryModel: Identifiable, Sendable {
    var id: Int?            // nil: chưa lưu vào database
    var name: String
    var desc: String
}
