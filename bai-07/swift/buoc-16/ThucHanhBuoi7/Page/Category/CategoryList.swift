import SwiftUI

struct CategoryList: View {
    @State private var isAdding = false

    var body: some View {
        NavigationStack {
            CategoryBuilder()
                .navigationTitle("Category List")
                .toolbar {
                    Button("Add New Category", systemImage: "plus") { isAdding = true }
                }
        }
        .sheet(isPresented: $isAdding) {
            CategoryAdd(category: nil)
        }
    }
}

#Preview {
    CategoryList()
        .environment(CategoryViewModel())
}
