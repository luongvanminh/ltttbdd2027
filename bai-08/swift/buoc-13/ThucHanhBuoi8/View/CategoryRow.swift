import SwiftUI

struct CategoryRow: View {
    let category: CategoryModel
    let onDelete: () -> Void
    let onEdit: () -> Void

    var body: some View {
        HStack(spacing: 16) {
            // Chữ cái đầu của tên, nằm trong hình tròn
            Text(String(category.name.prefix(1)))
                .font(.headline)
                .frame(width: 40, height: 40)
                .background(Color(white: 0.88), in: Circle())
            VStack(alignment: .leading, spacing: 4) {
                Text(category.name)
                    .font(.headline)
                Text(category.desc)
                    .font(.subheadline)
            }
            Spacer()
            Button("Delete", systemImage: "trash", action: onDelete)
                .tint(.red)
            Button("Edit", systemImage: "pencil", action: onEdit)
                .tint(.orange)
        }
        .labelStyle(.iconOnly)
        .buttonStyle(.borderless)    // mỗi nút nhận bấm riêng
    }
}
