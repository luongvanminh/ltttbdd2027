import Foundation
import SwiftData

@Model
final class CategoryModel {
    var name: String
    var desc: String

    // Xóa danh mục thì xóa luôn các sản phẩm của nó
    @Relationship(deleteRule: .cascade, inverse: \ProductModel.category)
    var products: [ProductModel] = []

    init(name: String, desc: String) {
        self.name = name
        self.desc = desc
    }
}
