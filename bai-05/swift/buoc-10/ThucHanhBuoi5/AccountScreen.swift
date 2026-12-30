import SwiftUI

struct AccountScreen: View {
    let account: Account?
    let onRegister: () -> Void
    let onEdit: () -> Void
    let onDelete: () -> Void

    var body: some View {
        if let account {
            // Bước 13 sẽ thay dòng này bằng thông tin đầy đủ
            Text("Hello, \(account.fullName)")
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

#Preview {
    AccountScreen(account: nil, onRegister: {}, onEdit: {}, onDelete: {})
}
