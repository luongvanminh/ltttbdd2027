import Foundation
import SwiftData

// Hình chụp thêm của một sản phẩm
@Model
final class ProductImageModel {
    var img: String
    var position: Int               // thứ tự hiển thị
    var product: ProductModel?

    init(img: String, position: Int, product: ProductModel?) {
        self.img = img
        self.position = position
        self.product = product
    }
}
