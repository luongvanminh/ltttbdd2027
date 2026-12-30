import SwiftUI

struct ItemCategoryView: View {
    let category: Category

    var body: some View {
        AssetImage(name: category.img ?? "")
            .frame(height: 120)
            .clipShape(RoundedRectangle(cornerRadius: 15))
            .accessibilityElement()
            .accessibilityLabel(category.name ?? "")
            .padding(16)    // padding bên trong nền
            .background(Color(hex: 0x8BABE7))
            .padding(.vertical, 4)    // khoảng cách giữa hai dòng
    }
}

#Preview {
    ItemCategoryView(category: Category(id: 1, name: "Nike", img: "nike.png"))
}
