import Foundation
import SwiftData

// Hai vai trò của hệ thống
enum UserRole: String, CaseIterable {
    case user = "User"      // người dùng: xem, đánh giá, mua hàng
    case admin = "Admin"    // quản trị: thêm, sửa, xóa dữ liệu
}

// @Model biến lớp thành một bảng, mỗi thuộc tính là một cột
@Model
final class UserModel {
    @Attribute(.unique) var username: String    // không có hai dòng trùng tên
    var salt: String
    var passwordHash: String                    // không lưu mật khẩu thật
    var fullName: String
    var gender: String
    var birthDate: Date?                        // nil: chưa có
    var email: String
    var phone: String
    var address: String
    var role: String

    // Xóa tài khoản thì xóa luôn các dòng thuộc về tài khoản đó
    @Relationship(deleteRule: .cascade, inverse: \RatingModel.user)
    var ratings: [RatingModel] = []

    @Relationship(deleteRule: .cascade, inverse: \CartItemModel.user)
    var cartItems: [CartItemModel] = []

    @Relationship(deleteRule: .cascade, inverse: \OrderModel.user)
    var orders: [OrderModel] = []

    init(form: RegisterForm, salt: String, passwordHash: String, role: UserRole) {
        self.username = form.username
        self.salt = salt
        self.passwordHash = passwordHash
        self.fullName = form.fullName
        self.gender = form.gender
        self.birthDate = form.birthDate
        self.email = form.email
        self.phone = form.phone
        self.address = form.address
        self.role = role.rawValue
    }

    var isAdmin: Bool { role == UserRole.admin.rawValue }
}
