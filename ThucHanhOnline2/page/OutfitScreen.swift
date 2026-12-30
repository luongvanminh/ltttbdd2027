import SwiftUI

private let allItems = ["Áo thun xanh", "Áo khoác đỏ", "Quần short", "Giày trắng", "Ba lô"]

struct OutfitScreen: View {
    // Chỉ nhớ món đã chọn, phần còn lại tính ra được
    @State private var chosen: [String] = []

    var body: some View {
        VStack(spacing: 16) {
            DropBox(
                title: "Tủ đồ",
                items: allItems.filter { !chosen.contains($0) },
                onDropItem: removeItem,
                onTapItem: addItem
            )
            DropBox(
                title: "Bộ đồ hôm nay",
                items: chosen,
                onDropItem: addItem,
                onTapItem: removeItem
            )
        }
        .padding()
        .navigationTitle("Phối đồ")
        .navigationBarTitleDisplayMode(.inline)
    }

    // Xóa trước rồi thêm, để thả lại vào chính ô này không bị lặp
    private func addItem(_ item: String) {
        withAnimation {
            chosen.removeAll { $0 == item }
            chosen.append(item)
        }
    }

    private func removeItem(_ item: String) {
        withAnimation { chosen.removeAll { $0 == item } }
    }
}

// Một ô nhận đồ: viền đậm lên khi có món đang ở phía trên
struct DropBox: View {
    let title: String
    let items: [String]
    let onDropItem: (String) -> Void
    let onTapItem: (String) -> Void
    @State private var isOver = false

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text(title).font(.headline)
            // Tự xuống dòng khi hết chỗ
            LazyVGrid(columns: [GridItem(.adaptive(minimum: 130))], alignment: .leading) {
                ForEach(items, id: \.self) { item in
                    Text(item)
                        .padding(.horizontal, 16)
                        .padding(.vertical, 12)
                        .background(.tint.opacity(0.15), in: RoundedRectangle(cornerRadius: 8))
                        // Cách thay thế: chạm để chuyển sang ô kia
                        .onTapGesture { onTapItem(item) }
                        .accessibilityAddTraits(.isButton)
                        // Nhấn giữ rồi kéo: gửi tên món đi
                        .draggable(item)
                }
            }
        }
        .padding()
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .topLeading)
        .contentShape(Rectangle())
        .overlay {
            RoundedRectangle(cornerRadius: 16)
                .stroke(isOver ? Color.accentColor : Color.gray, lineWidth: isOver ? 3 : 1)
        }
        .dropDestination(for: String.self) { dropped, _ in
            // Chữ kéo từ ứng dụng khác sang thì không nhận
            guard let item = dropped.first, allItems.contains(item) else { return false }
            onDropItem(item)
            return true
        } isTargeted: { isOver = $0 }
    }
}

#Preview {
    NavigationStack {
        OutfitScreen()
    }
}
