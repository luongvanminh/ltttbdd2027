import SwiftData
import SwiftUI

struct LoginScreen: View {
    @Environment(AuthViewModel.self) private var auth
    @Environment(\.modelContext) private var context
    @State private var username = ""
    @State private var password = ""
    @State private var role = UserRole.user
    @State private var showPassword = false

    var body: some View {
        NavigationStack {
            Form {
                Section {
                    TextField("Username", text: $username)
                        .textInputAutocapitalization(.never)
                        .autocorrectionDisabled()
                    PasswordField(title: "Password", text: $password, isShown: showPassword)
                    Toggle("Show password", isOn: $showPassword)
                    // Danh sách thả xuống chọn vai trò
                    Picker("Role", selection: $role) {
                        ForEach(UserRole.allCases, id: \.self) { item in
                            Text(item.rawValue).tag(item)
                        }
                    }
                }
                if let message = auth.message {
                    Text(message).foregroundStyle(.red)
                }
                Section {
                    Button("Login") {
                        Task { await auth.login(username, password, role: role, in: context) }
                    }
                    .disabled(auth.isLoading)
                    NavigationLink("Create a new account") {
                        RegisterScreen()
                    }
                }
            }
            .navigationTitle("Login")
            .overlay {
                if auth.isLoading { ProgressView() }
            }
        }
    }
}

#Preview {
    LoginScreen()
        .environment(AuthViewModel())
        .modelContainer(for: UserModel.self, inMemory: true)    // database tạm cho Preview
}
