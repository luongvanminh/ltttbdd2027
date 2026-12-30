import SwiftUI

struct CategoryAdd: View {
    let category: CategoryModel?        // nil: thêm mới

    @Environment(CategoryViewModel.self) private var categoryViewModel
    @Environment(\.dismiss) private var dismiss
    @State private var name: String
    @State private var desc: String

    // Điền sẵn dữ liệu cũ khi sửa
    init(category: CategoryModel?) {
        self.category = category
        _name = State(initialValue: category?.name ?? "")
        _desc = State(initialValue: category?.desc ?? "")
    }

    var body: some View {
        NavigationStack {
            Form {
                TextField("Enter name", text: $name)
                TextField("Enter description", text: $desc, axis: .vertical)
                    .lineLimit(7, reservesSpace: true)
                Button("Save") {
                    categoryViewModel.save(CategoryModel(id: category?.id, name: name, desc: desc))
                    dismiss()
                }
                .frame(maxWidth: .infinity)
            }
            .navigationTitle(category == nil ? "Add New Category" : "Update Category")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close", systemImage: "xmark") { dismiss() }
                }
            }
        }
    }
}

#Preview {
    CategoryAdd(category: nil)
        .environment(CategoryViewModel())
}
