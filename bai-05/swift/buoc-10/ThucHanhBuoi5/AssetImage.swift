import SwiftUI

struct AssetImage: View {
    let name: String

    var body: some View {
        // Color.clear giữ đúng kích thước, hình phủ lên trên rồi cắt phần thừa
        Color.clear
            .overlay {
                if let image = UIImage(named: name) {
                    Image(uiImage: image)
                        .resizable()
                        .scaledToFill()
                } else {
                    // Ô xám khi không tìm thấy file
                    Color(white: 0.8)
                }
            }
            .clipped()
    }
}

#Preview {
    AssetImage(name: "banner.png")
        .frame(height: 180)
        .padding()
}
