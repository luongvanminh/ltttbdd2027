import SwiftUI

struct LoginScreen: View {
    @Environment(AuthViewModel.self) private var authViewModel
    @State private var isRegister = false
    @State private var username = ""
    @State private var password = ""
    @State private var confirm = ""
    @State private var showPassword = false

    private var title: String { isRegister ? "Register" : "Login" }

    var body: some View {
        NavigationStack {
            Form {
                Section {
                    TextField("Username", text: $username)
                        .textInputAutocapitalization(.never)
                        .autocorrectionDisabled()
                    PasswordField(label: "Password", text: $password, isVisible: $showPassword)
                    if isRegister {
                        PasswordField(label: "Confirm password", text: $confirm, isVisible: $showPassword)
                    }
                }
                if let message = authViewModel.message {
                    Text(message).foregroundStyle(.red)
                }
                Section {
                    Button(action: submit) {
                        if authViewModel.isLoading {
                            ProgressView()
                        } else {
                            Text(title)
                        }
                    }
                    .frame(maxWidth: .infinity)
                    Button(isRegister ? "Already have an account? Login" : "Create a new account") {
                        isRegister.toggle()
                        password = ""
                        confirm = ""
                        authViewModel.clearMessage()
                    }
                    .frame(maxWidth: .infinity)
                }
                .disabled(authViewModel.isLoading)      // khóa nút khi đang xử lý
            }
            .navigationTitle(title)
            .navigationBarTitleDisplayMode(.inline)
        }
    }

    private func submit() {
        if isRegister {
            authViewModel.register(username: username, password: password, confirm: confirm)
        } else {
            authViewModel.login(username: username, password: password)
        }
    }
}

// Ô mật khẩu có nút hiện, ẩn
struct PasswordField: View {
    let label: String
    @Binding var text: String
    @Binding var isVisible: Bool

    var body: some View {
        HStack {
            Group {
                if isVisible {
                    TextField(label, text: $text)
                } else {
                    SecureField(label, text: $text)
                }
            }
            .textInputAutocapitalization(.never)
            .autocorrectionDisabled()
            Button(
                isVisible ? "Hide password" : "Show password",
                systemImage: isVisible ? "eye.slash" : "eye"
            ) { isVisible.toggle() }
                .labelStyle(.iconOnly)
                .buttonStyle(.borderless)
        }
    }
}

#Preview {
    LoginScreen()
        .environment(AuthViewModel())
}
