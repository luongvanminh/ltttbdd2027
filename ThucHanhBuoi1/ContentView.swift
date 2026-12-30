import SwiftUI

struct ContentView: View {
    var body: some View {
        VStack {
            // Bài cần nhập liệu hoặc hộp thoại: chỉ bỏ // ở MỘT dòng
            // Bai1Screen()
            // Bai25Screen()
            // Bai26Screen()
            Bai27Screen()
        }
        // Các bài chỉ cần code: gọi hàm, xem kết quả ở khung Console
        .onAppear { chayCacBai() }
    }
}

#Preview {
    ContentView()
}
