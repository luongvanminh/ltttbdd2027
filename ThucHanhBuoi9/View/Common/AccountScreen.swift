import SwiftUI

// Hồ sơ và nút đăng xuất, dùng chung cho hai khu
struct AccountScreen: View {
    let user: UserModel
    @Environment(AuthViewModel.self) private var auth
    @State private var isAsking = false

    var body: some View {
        NavigationStack {
            List {
                Section {
                    HStack(spacing: 16) {
                        Image(systemName: "person.crop.circle.fill")
                            .font(.system(size: 56))
                            .foregroundStyle(.tint)
                        VStack(alignment: .leading, spacing: 4) {
                            Text(user.fullName).font(.title3.bold())
                            Text("Role: \(user.role)").foregroundStyle(.secondary)
                        }
                    }
                }
                Section("Profile") {
                    LabeledContent("Username", value: user.username)
                    LabeledContent("Gender", value: user.gender)
                    LabeledContent("Date of birth", value: user.birthDate?.dayText ?? "N/A")
                    LabeledContent("Email", value: textOrNA(user.email))
                    LabeledContent("Phone", value: textOrNA(user.phone))
                    LabeledContent("Address", value: textOrNA(user.address))
                }
                if !user.isAdmin {
                    Section("Shopping") {
                        NavigationLink("Purchased orders") {
                            OrderList(user: user)
                        }
                    }
                }
                Section {
                    Button("Logout", role: .destructive) { isAsking = true }
                }
            }
            .navigationTitle("My Account")
            .alert("Logout", isPresented: $isAsking) {
                Button("Logout", role: .destructive) { auth.logout() }
                Button("Cancel", role: .cancel) { }
            } message: {
                Text("Do you want to logout?")
            }
        }
    }

    private func textOrNA(_ text: String) -> String {
        text.isEmpty ? "N/A" : text
    }
}
