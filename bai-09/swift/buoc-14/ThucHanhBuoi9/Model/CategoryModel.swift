import Foundation
import SwiftData

@Model
final class CategoryModel {
    var name: String
    var desc: String

    init(name: String, desc: String) {
        self.name = name
        self.desc = desc
    }
}
