import SwiftUI

// Cho biết biểu mẫu mở ra để thêm mới (category là nil) hay để sửa
struct CategoryForm: Identifiable {
    let id = UUID()
    let category: CategoryModel?
}

struct CategoryList: View {
    @State private var form: CategoryForm?      // nil: biểu mẫu đang đóng

    var body: some View {
        NavigationStack {
            CategoryBuilder(onEdit: { form = CategoryForm(category: $0) })
                .navigationTitle("Category List")
                .toolbar {
                    Button("Add New Category", systemImage: "plus") { form = CategoryForm(category: nil) }
                }
        }
        .sheet(item: $form) { form in
            CategoryAdd(category: form.category)
        }
    }
}

#Preview {
    CategoryList()
        .environment(CategoryViewModel())
}
