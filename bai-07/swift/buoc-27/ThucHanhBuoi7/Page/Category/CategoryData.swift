import SwiftUI

// Danh sách các danh mục
struct CategoryBuilder: View {
    let onEdit: (CategoryModel) -> Void

    @Environment(CategoryViewModel.self) private var categoryViewModel

    var body: some View {
        if let categories = categoryViewModel.categories {
            List(categories) { category in
                CategoryItem(
                    category: category,
                    onDelete: {
                        if let id = category.id { categoryViewModel.delete(id: id) }
                    },
                    onEdit: { onEdit(category) }
                )
            }
        } else {
            ProgressView()      // đang tải
        }
    }
}

// Một danh mục trong danh sách
struct CategoryItem: View {
    let category: CategoryModel
    let onDelete: () -> Void
    let onEdit: () -> Void

    var body: some View {
        HStack(spacing: 16) {
            Text("\(category.id ?? 0)")
                .bold()
                .frame(width: 40, height: 40)
                .background(Color(white: 0.88), in: Circle())
            VStack(alignment: .leading, spacing: 4) {
                Text(category.name).font(.headline)
                Text(category.desc).font(.subheadline)
            }
            Spacer()
            Button("Delete", systemImage: "trash", action: onDelete)
                .tint(.red)
            Button("Edit", systemImage: "pencil", action: onEdit)
                .tint(.orange)
        }
        .labelStyle(.iconOnly)          // chỉ hiện biểu tượng
        .buttonStyle(.borderless)       // để bấm đúng từng nút trong một dòng
    }
}

#Preview {
    CategoryBuilder(onEdit: { _ in })
        .environment(CategoryViewModel())
}
