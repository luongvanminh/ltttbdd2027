import Foundation
import SwiftData

// Một người chấm một sản phẩm từ 1 đến 5 sao
@Model
final class RatingModel {
    var stars: Int
    var user: UserModel?
    var product: ProductModel?

    init(stars: Int, user: UserModel, product: ProductModel) {
        self.stars = stars
        self.user = user
        self.product = product
    }
}
