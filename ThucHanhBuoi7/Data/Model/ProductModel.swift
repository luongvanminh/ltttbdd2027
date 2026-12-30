nonisolated struct ProductModel: Identifiable, Sendable {
    var id: Int?            // nil: chưa lưu vào database
    var name = ""
    var price = 0
    var img = ""            // tên file hoặc link của hình
    var desc = ""
    var catId = 0           // id của danh mục
}
