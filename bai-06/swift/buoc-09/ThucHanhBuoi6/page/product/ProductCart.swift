import SwiftUI

struct ProductCart: View {
    var body: some View {
        VStack {
            Text("Danh sách hàng hóa đã chọn")
                .font(.system(size: 24))
                .foregroundStyle(Color.cartTitleColor)
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity)
    }
}

#Preview {
    ProductCart()
}
