import Foundation
import SwiftData

@Model
final class ProductModel {
    var name: String
    var price: Int
    var img: String                 // tên file hình hoặc link trên mạng
    var desc: String
    var category: CategoryModel?    // danh mục của sản phẩm

    init(name: String, price: Int, img: String, desc: String, category: CategoryModel?) {
        self.name = name
        self.price = price
        self.img = img
        self.desc = desc
        self.category = category
    }
}
