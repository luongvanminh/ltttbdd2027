import Foundation
import SwiftData

// @Model biến lớp thành một bảng, mỗi thuộc tính là một cột
@Model
final class CategoryModel {
    var name: String
    var desc: String

    init(name: String, desc: String) {
        self.name = name
        self.desc = desc
    }
}
