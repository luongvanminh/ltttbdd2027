import SwiftUI

struct DeleteFlowDemo: View {
    @Binding var banner: BannerMessage?    // do màn hình bên ngoài giữ

    @State private var items = sampleProducts
    @State private var pending: SampleProduct?    // sản phẩm đang hỏi xóa
    @State private var showAlert = false

    var body: some View {
        VStack(spacing: 0) {
            ForEach(items) { product in
                HStack {
                    Text(product.name)
                    Spacer()
                    Button {
                        pending = product
                        showAlert = true
                    } label: {
                        Image(systemName: "trash")
                            .padding(12)
                    }
                    .accessibilityLabel("Xóa \(product.name)")
                }
            }
        }
        .alert("Xóa sản phẩm?", isPresented: $showAlert, presenting: pending) { product in
            Button("Hủy", role: .cancel) {}
            Button("Xóa", role: .destructive) { delete(product) }
        } message: { product in
            Text("Bạn muốn xóa \(product.name) khỏi danh sách?")
        }
    }

    private func delete(_ product: SampleProduct) {
        guard let index = items.firstIndex(of: product) else { return }
        items.remove(at: index)
        banner = BannerMessage(text: "Đã xóa \(product.name)", actionTitle: "HOÀN TÁC") {
            items.insert(product, at: min(index, items.count))
        }
    }
}

// Màn hình nhỏ để xem thử: giữ banner và hiện MessageBanner ở dưới
private struct DeleteFlowPreview: View {
    @State private var banner: BannerMessage?

    var body: some View {
        ScrollView {
            DeleteFlowDemo(banner: $banner)
                .padding()
        }
        .safeAreaInset(edge: .bottom) {
            if let banner {
                MessageBanner(message: banner) { self.banner = nil }
            }
        }
    }
}

#Preview {
    DeleteFlowPreview()
        .appTheme()
}
