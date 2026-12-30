import SwiftUI

// Ô nhập mật khẩu: hiện chữ hoặc hiện dấu chấm, tùy theo isShown
struct PasswordField: View {
    let title: String
    @Binding var text: String
    let isShown: Bool

    var body: some View {
        if isShown {
            TextField(title, text: $text)
                .textInputAutocapitalization(.never)
                .autocorrectionDisabled()
        } else {
            SecureField(title, text: $text)
        }
    }
}
