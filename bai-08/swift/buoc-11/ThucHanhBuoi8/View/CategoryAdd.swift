import SwiftData
import SwiftUI

struct CategoryAdd: View {
    @Environment(\.modelContext) private var context    // nơi thêm, sửa, xóa dữ liệu
    @Environment(\.dismiss) private var dismiss         // lệnh đóng biểu mẫu
    @State private var name = ""
    @State private var desc = ""

    var body: some View {
        NavigationStack {
            Form {
                TextField("Enter name", text: $name)
                TextField("Enter description", text: $desc, axis: .vertical)
                    .lineLimit(5, reservesSpace: true)
            }
            .navigationTitle("Add New Category")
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
        context.insert(CategoryModel(name: name, desc: desc))
        dismiss()
    }
}
