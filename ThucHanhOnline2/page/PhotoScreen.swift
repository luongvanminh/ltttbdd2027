import SwiftUI

// Bản tạm, Bước 12 sẽ thay bằng màn hình xem ảnh
struct PhotoScreen: View {
    let productId: Int

    var body: some View {
        Text("Ảnh sản phẩm số \(productId)")
    }
}

#Preview {
    PhotoScreen(productId: 1)
}
