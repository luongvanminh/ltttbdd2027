package com.minhlv.thuchanhbuoi9.admin.data

import com.minhlv.thuchanhbuoi9.data.helper.BaseDatabaseHelper
import com.minhlv.thuchanhbuoi9.data.model.RegisterForm
import com.minhlv.thuchanhbuoi9.data.model.UserModel

// ================= TÀI KHOẢN QUẢN TRỊ MẶC ĐỊNH =================
// Khi ứng dụng khởi động, nếu chưa có tài khoản "admin"
// thì hệ thống tự tạo một tài khoản quản trị:
//     Tên đăng nhập : admin
//     Mật khẩu      : abCD12@%
//     Quyền         : admin (UserModel.ROLE_ADMIN)
// Mật khẩu được băm trước khi lưu như mọi tài khoản khác.
// Ghi mật khẩu trong mã nguồn chỉ dùng cho bài thực hành; ứng dụng
// thật phải buộc đổi mật khẩu ở lần đăng nhập đầu tiên.
object AdminSeeder {
    private const val USERNAME = "admin"          // tên đăng nhập mặc định
    private const val PASSWORD = "abCD12@%"       // mật khẩu mặc định

    suspend fun createDefaultAdmin(database: BaseDatabaseHelper) {
        val form = RegisterForm(
            username = USERNAME,
            password = PASSWORD,
            confirm = PASSWORD,
            fullName = "Administrator",
            gender = "Other",
            birthDate = 0
        )
        // Đã có tài khoản "admin" thì createAccount không tạo thêm
        database.createAccount(form, UserModel.ROLE_ADMIN)
    }
}
// ===============================================================
