import SwiftData
import SwiftUI

struct CategoryList: View {
    // Đọc bảng, xếp theo tên. Bảng thay đổi thì danh sách tự đổi
    @Query(sort: \CategoryModel.name) private var categories: [CategoryModel]
    @Environment(\.modelContext) private var context
    @State private var isAdding = false
    @State private var editing: CategoryModel?    // danh mục đang sửa

    var body: some View {
        NavigationStack {
            List(categories) { category in
                CategoryRow(
                    category: category,
                    onDelete: { context.delete(category) },
                    onEdit: { editing = category }
                )
            }
            .overlay {
                if categories.isEmpty {
                    ContentUnavailableView {
                        Label("No category yet", systemImage: "tray")
                    } actions: {
                        Button("Load sample data") {
                            SampleData.loadCategories(into: context)
                        }
                    }
                }
            }
            .navigationTitle("Category List")
            .toolbar {
                Button("Add New", systemImage: "plus") { isAdding = true }
            }
            .sheet(isPresented: $isAdding) {
                CategoryAdd(category: nil)
            }
            .sheet(item: $editing) { category in
                CategoryAdd(category: category)
            }
        }
    }
}
