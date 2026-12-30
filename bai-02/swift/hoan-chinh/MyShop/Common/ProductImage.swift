import SwiftUI

struct ProductImage: View {
    var height: CGFloat = 160

    var body: some View {
        Image("place_holder_product")
            .resizable()
            .scaledToFill()
            .frame(minWidth: 0, maxWidth: .infinity, minHeight: height, maxHeight: height)
            .clipped()    // cắt phần ảnh thừa
            .accessibilityLabel("Ảnh sản phẩm")    // mô tả cho VoiceOver
    }
}

#Preview {
    ProductImage()
}
