import SwiftData
import SwiftUI

struct AdminCategoryList: View {
    // Đọc bảng, xếp theo tên. Bảng thay đổi thì danh sách tự đổi
    @Query(sort: \CategoryModel.name) private var categories: [CategoryModel]
    @Environment(\.modelContext) private var context
    @State private var isAdding = false
    @State private var editing: CategoryModel?    // danh mục đang sửa

    var body: some View {
        NavigationStack {
            List(categories) { category in
                CategoryRow(category: category)
                    // Vuốt sang trái mới hiện hai nút
                    .swipeActions(edge: .trailing, allowsFullSwipe: false) {
                        Button("Delete", systemImage: "trash", role: .destructive) {
                            context.delete(category)
                            try? context.save()
                        }
                        Button("Edit", systemImage: "pencil") { editing = category }
                            .tint(.blue)
                    }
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
            .navigationTitle("Manage Categories")
            .toolbar {
                Button("Add New", systemImage: "plus") { isAdding = true }
            }
            .sheet(isPresented: $isAdding) {
                AdminCategoryForm(category: nil)
            }
            .sheet(item: $editing) { category in
                AdminCategoryForm(category: category)
            }
        }
    }
}
