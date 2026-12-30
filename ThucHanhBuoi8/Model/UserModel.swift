import Foundation
import SwiftData

@Model
final class UserModel {
    @Attribute(.unique) var username: String    // không có hai dòng trùng tên
    var salt: String
    var passwordHash: String                    // không lưu mật khẩu thật

    init(username: String, salt: String, passwordHash: String) {
        self.username = username
        self.salt = salt
        self.passwordHash = passwordHash
    }
}
