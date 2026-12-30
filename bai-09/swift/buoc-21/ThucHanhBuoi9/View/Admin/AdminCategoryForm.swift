import SwiftData
import SwiftUI

struct AdminCategoryForm: View {
    let category: CategoryModel?                         // nil: thêm mới
    @Environment(\.modelContext) private var context    // nơi thêm, sửa, xóa dữ liệu
    @Environment(\.dismiss) private var dismiss         // lệnh đóng biểu mẫu
    @State private var name: String
    @State private var desc: String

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
                    .lineLimit(5, reservesSpace: true)
            }
            .navigationTitle(category == nil ? "Add New Category" : "Update Category")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") { dismiss() }
                }
                ToolbarItem(placement: .confirmationAction) {
                    Button("Save") { save() }
                }
            }
        }
    }

    private func save() {
        if let category {
            category.name = name    // gán giá trị mới, SwiftData tự ghi vào database
            category.desc = desc
        } else {
            context.insert(CategoryModel(name: name, desc: desc))
        }
        try? context.save()
        dismiss()
    }
}
