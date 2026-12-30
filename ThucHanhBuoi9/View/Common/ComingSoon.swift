import SwiftUI

// Màn hình tạm cho các mục chưa làm
struct ComingSoon: View {
    let title: String

    var body: some View {
        NavigationStack {
            ContentUnavailableView("Coming soon", systemImage: "hammer")
                .navigationTitle(title)
        }
    }
}
