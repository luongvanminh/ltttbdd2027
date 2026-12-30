import SwiftData
import SwiftUI

struct LoginScreen: View {
    @Environment(AuthViewModel.self) private var auth
    @Environment(\.modelContext) private var context
    @State private var isRegister = false
    @State private var username = ""
    @State private var password = ""
    @State private var confirm = ""
    @State private var showPassword = false

    var body: some View {
        NavigationStack {
            Form {
                Section {
                    TextField("Username", text: $username)
                        .textInputAutocapitalization(.never)
                        .autocorrectionDisabled()
                    passwordField("Password", text: $password)
                    if isRegister {
                        passwordField("Confirm password", text: $confirm)
                    }
                    Toggle("Show password", isOn: $showPassword)
                }
                if let message = auth.message {
                    Text(message).foregroundStyle(.red)
                }
                Section {
                    Button(isRegister ? "Register" : "Login") { submit() }
                        .disabled(auth.isLoading)
                    Button(isRegister ? "Already have an account? Login" : "Create a new account") {
                        isRegister.toggle()
                        auth.message = nil
                    }
                }
            }
            .navigationTitle(isRegister ? "Register" : "Login")
            .overlay {
                if auth.isLoading { ProgressView() }
            }
        }
    }

    // Hiện chữ hoặc hiện dấu chấm, tùy theo showPassword
    @ViewBuilder
    private func passwordField(_ title: String, text: Binding<String>) -> some View {
        if showPassword {
            TextField(title, text: text)
                .textInputAutocapitalization(.never)
                .autocorrectionDisabled()
        } else {
            SecureField(title, text: text)
        }
    }

    private func submit() {
        Task {
            if isRegister {
                await auth.register(username, password, confirm, in: context)
            } else {
                await auth.login(username, password, in: context)
            }
        }
    }
}
