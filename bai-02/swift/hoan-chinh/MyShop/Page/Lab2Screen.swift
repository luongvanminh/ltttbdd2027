import SwiftUI

struct Lab2Screen: View {
    @Binding var darkMode: Bool    // do ContentView giữ, xem Bước 22

    @State private var cartCount = 0
    @State private var banner: BannerMessage?

    var body: some View {
        NavigationStack {
            // cuộn tạm; danh sách dài sẽ dùng LazyVStack (Bài 4)
            ScrollView {
                VStack(spacing: 16) {
                    HomeHeader(userName: "Minh", cartCount: cartCount) {
                        banner = BannerMessage(text: "Giỏ hàng có \(cartCount) sản phẩm")
                    }
                    SectionCard(title: "Danh mục") {
                        CategoryChips(categories: sampleCategories)
                    }
                    SectionCard(title: "Sản phẩm") {
                        ForEach(sampleProducts) { product in
                            ProductCard(
                                product: product,
                                onAddToCart: { cartCount += 1 },
                                onDetail: {
                                    banner = BannerMessage(text: "Chi tiết \(product.name): làm ở bài sau")
                                }
                            )
                        }
                    }
                    SectionCard(title: "Modifier") { ModifierDemo() }
                    SectionCard(title: "HStack, VStack, Spacer") { LayoutDemo() }
                    SectionCard(title: "Kiểu chữ của theme") { TypographyDemo() }
                    SectionCard(title: "Nút bấm") { ButtonGallery() }
                    SectionCard(title: "Thanh tiến trình") { FakeLoading() }
                    SectionCard(title: "Hộp thoại và thông báo") { DeleteFlowDemo(banner: $banner) }
                    SectionCard(title: "Theme và tùy biến") {
                        Toggle("Chế độ tối", isOn: $darkMode)
                        StyleDemo()
                    }
                }
                .padding(16)
            }
            .navigationTitle("My Shop")
        }
        // chừa chỗ ở mép dưới để hiện thông báo
        .safeAreaInset(edge: .bottom) {
            if let banner {
                MessageBanner(message: banner) { self.banner = nil }
            }
        }
    }
}

#Preview("Sáng") {
    Lab2Screen(darkMode: .constant(false))
        .appTheme()
}

#Preview("Tối") {
    Lab2Screen(darkMode: .constant(false))
        .appTheme()
        .preferredColorScheme(.dark)
}
