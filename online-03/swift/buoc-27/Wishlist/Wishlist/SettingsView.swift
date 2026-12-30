import SwiftUI

struct SettingsView: View {
    @Environment(\.dismiss) private var dismiss
    @AppStorage(Settings.pushKey) private var push = false

    var body: some View {
        NavigationStack {
            Form {
                Toggle("Nhận thông báo từ cửa hàng", isOn: $push)
            }
            .navigationTitle("Cài đặt")
            .toolbar {
                Button("Xong") { dismiss() }
            }
        }
    }
}
