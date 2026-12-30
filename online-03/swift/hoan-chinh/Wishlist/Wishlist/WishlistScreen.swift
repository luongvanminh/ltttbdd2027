import SwiftUI

struct ItemCard: View {
    let item: Item
    let onToggle: () -> Void
    let onEdit: () -> Void
    let onDelete: () -> Void

    var body: some View {
        HStack(spacing: 12) {
            Button(action: onToggle) {
                Image(systemName: item.bought ? "checkmark.square.fill" : "square")
            }
            .accessibilityLabel("Đã mua")

            VStack(alignment: .leading, spacing: 2) {
                Text(item.name)
                    .font(.headline)
                    .strikethrough(item.bought)
                Text("\(item.price, format: .number.precision(.fractionLength(0))) đ")
                if !item.note.isEmpty {
                    Text(item.note)
                        .font(.footnote)
                        .foregroundStyle(.secondary)
                }
            }
            Spacer()

            Button(action: onEdit) { Image(systemName: "pencil") }
                .accessibilityLabel("Sửa")
            Button(action: onDelete) { Image(systemName: "trash") }
                .accessibilityLabel("Xóa")
        }
        .buttonStyle(.borderless)      // mỗi nút trong dòng bấm riêng được
    }
}

struct WishlistScreen: View {
    let items: [Item]
    let onAdd: () -> Void
    let onEdit: (Item) -> Void
    let onToggle: (Item) -> Void
    let onDelete: (Item) -> Void

    @State private var hideBought = false
    @State private var showSettings = false

    private var shown: [Item] {
        hideBought ? items.filter { !$0.bought } : items
    }

    private var total: Double {
        shown.reduce(0) { $0 + $1.price }
    }

    var body: some View {
        NavigationStack {
            List {
                Section {
                    Toggle("Ẩn món đã mua", isOn: $hideBought)
                    Text("Tổng: \(total, format: .number.precision(.fractionLength(0))) đ")
                }
                ForEach(shown) { item in
                    ItemCard(
                        item: item,
                        onToggle: { onToggle(item) },
                        onEdit: { onEdit(item) },
                        onDelete: { onDelete(item) }
                    )
                }
            }
            .navigationTitle("Wishlist")
            .toolbar {
                Button("Cài đặt", systemImage: "gearshape") { showSettings = true }
                Button("Thêm", systemImage: "plus", action: onAdd)
            }
            .sheet(isPresented: $showSettings) { SettingsView() }
        }
    }
}
