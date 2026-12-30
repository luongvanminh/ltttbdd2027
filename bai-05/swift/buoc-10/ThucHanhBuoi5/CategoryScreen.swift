import SwiftUI

struct CategoryScreen: View {
    var body: some View {
        VStack(spacing: 0) {
            ScreenTitle(text: "Category list")
            ScrollView {
                LazyVStack(spacing: 0) {
                    ForEach(sampleCategories) { category in
                        ItemCategoryView(category: category)
                    }
                }
            }
        }
    }
}

// Một dòng danh mục: logo và tên, trên nền xanh
struct ItemCategoryView: View {
    let category: Category

    var body: some View {
        HStack(spacing: 16) {
            AssetImage(name: category.logo)
                .frame(width: 72, height: 72)
                .clipShape(RoundedRectangle(cornerRadius: 15))
                .accessibilityHidden(true)
            Text(category.name)
                .font(.title3.bold())
            Spacer()
        }
        .padding(16)    // padding bên trong nền
        .background(Color.itemBackground)
        .padding(.vertical, 4)    // khoảng cách giữa hai dòng
    }
}

#Preview {
    CategoryScreen()
}
