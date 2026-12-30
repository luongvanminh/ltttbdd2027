import SwiftUI

struct ProductList: View {
    var body: some View {
        Text("Product List page")
            .font(.titleStyle)
            .foregroundStyle(Color.titleColor)
            .padding(16)
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
    }
}

#Preview {
    ProductList()
}
