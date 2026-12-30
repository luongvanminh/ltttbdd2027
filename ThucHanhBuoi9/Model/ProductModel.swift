import Foundation
import SwiftData

@Model
final class ProductModel {
    var name: String
    var price: Int
    var img: String                 // hình chính: tên file hoặc link trên mạng
    var desc: String
    var stock: Int                  // số lượng hàng tồn kho
    var category: CategoryModel?    // danh mục của sản phẩm

    // Xóa sản phẩm thì xóa luôn các hình chụp thêm của nó
    @Relationship(deleteRule: .cascade, inverse: \ProductImageModel.product)
    var images: [ProductImageModel] = []

    @Relationship(deleteRule: .cascade, inverse: \RatingModel.product)
    var ratings: [RatingModel] = []

    @Relationship(deleteRule: .cascade, inverse: \CartItemModel.product)
    var cartItems: [CartItemModel] = []

    init(
        name: String, price: Int, img: String, desc: String, stock: Int, category: CategoryModel?
    ) {
        self.name = name
        self.price = price
        self.img = img
        self.desc = desc
        self.stock = stock
        self.category = category
    }

    // Hình chính đứng đầu, sau đó là các hình chụp thêm theo thứ tự
    var allImages: [String] {
        [img] + images.sorted { $0.position < $1.position }.map(\.img)
    }
}
