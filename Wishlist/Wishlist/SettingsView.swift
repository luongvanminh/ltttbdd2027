import SwiftUI

struct SettingsView: View {
    @Environment(\.dismiss) private var dismiss
    @AppStorage(Settings.pushKey) private var push = false
    @AppStorage(Settings.trackingKey) private var track = false

    var body: some View {
        NavigationStack {
            Form {
                Toggle("Nhận thông báo từ cửa hàng", isOn: $push)
                Section {
                    Toggle("Chia sẻ thống kê ẩn danh", isOn: $track)
                } footer: {
                    Text("Chỉ đếm lượt dùng, không gửi nội dung bạn nhập")
                }
            }
            .onChange(of: track) { _, on in Tracker.setAllowed(on) }
            .navigationTitle("Cài đặt")
            .toolbar {
                Button("Xong") { dismiss() }
            }
        }
    }
}
