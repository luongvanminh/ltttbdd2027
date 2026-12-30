import SwiftUI

struct AssetImage: View {
    let name: String

    var body: some View {
        if let image = UIImage(named: name) {
            Image(uiImage: image)
                .resizable()
        } else {
            // Hiện biểu tượng khi không tìm thấy file
            Image(systemName: "photo")
        }
    }
}

#Preview {
    AssetImage(name: "nike_01.jpg")
        .scaledToFit()
        .frame(height: 100)
}
