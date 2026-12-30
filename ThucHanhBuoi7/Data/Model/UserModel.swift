// Không có mật khẩu: mật khẩu không đi ra khỏi phần database
nonisolated struct UserModel: Identifiable, Sendable {
    let id: Int
    let username: String
}
