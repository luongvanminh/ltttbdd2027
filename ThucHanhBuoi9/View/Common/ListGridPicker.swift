import SwiftUI

// Hai nút chọn cách xem: danh sách hoặc lưới
struct ListGridPicker: View {
    @Binding var isGrid: Bool

    var body: some View {
        Picker("View mode", selection: $isGrid.animation()) {
            Text("List").tag(false)
            Text("Grid").tag(true)
        }
        .pickerStyle(.segmented)
        .padding(.horizontal, 16)
        .padding(.vertical, 8)
    }
}
