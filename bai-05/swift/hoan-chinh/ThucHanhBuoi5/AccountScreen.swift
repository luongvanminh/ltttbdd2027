import SwiftUI

struct AccountScreen: View {
    let account: Account?
    let onRegister: () -> Void
    let onEdit: () -> Void
    let onDelete: () -> Void

    var body: some View {
        if let account {
            AccountDetail(account: account, onEdit: onEdit, onDelete: onDelete)
        } else {
            NoAccount(onRegister: onRegister)
        }
    }
}

// Chưa có tài khoản
struct NoAccount: View {
    let onRegister: () -> Void

    var body: some View {
        VStack(spacing: 8) {
            Image(systemName: "person.crop.circle.fill")
                .font(.system(size: 88))
                .foregroundStyle(.secondary)
            Text("No account yet")
            Button("Register", action: onRegister)
                .buttonStyle(.borderedProminent)
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

// Đã có tài khoản: hiện thông tin, nút Edit và Delete
struct AccountDetail: View {
    let account: Account
    let onEdit: () -> Void
    let onDelete: () -> Void

    // false: chưa mở hộp thoại hỏi lại
    @State private var confirmDelete = false

    var body: some View {
        List {
            VStack(spacing: 8) {
                AssetImage(name: avatarFile(account.gender))
                    .frame(width: 120, height: 120)
                    .clipShape(Circle())
                    .accessibilityHidden(true)
                Text(account.fullName)
                    .font(.title2)
            }
            .frame(maxWidth: .infinity)

            Section {
                LabeledContent("Gender", value: account.gender)
                LabeledContent("Date of birth", value: formatDate(account.birthDate))
                LabeledContent("Email", value: account.email)
                LabeledContent("Phone", value: account.phone)
                LabeledContent("Address", value: account.address)
            }

            Section {
                Button("Edit", action: onEdit)
                Button("Delete", role: .destructive) { confirmDelete = true }
            }
        }
        .alert("Delete account", isPresented: $confirmDelete) {
            Button("Delete", role: .destructive, action: onDelete)
            Button("Cancel", role: .cancel) {}
        } message: {
            Text("Do you want to delete this account?")
        }
    }

    // Tên file ảnh đại diện theo giới tính
    private func avatarFile(_ gender: String) -> String {
        switch gender {
        case "Male": "avatar_male.png"
        case "Female": "avatar_female.png"
        default: "avatar_other.png"
        }
    }
}

#Preview {
    AccountScreen(
        account: Account(
            fullName: "Luong Van Minh", gender: "Male", birthDate: .now,
            email: "minh@example.com", phone: "0901234567", address: "Ho Chi Minh City"
        ),
        onRegister: {}, onEdit: {}, onDelete: {}
    )
}
