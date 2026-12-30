import SwiftUI

struct ProductListScreen: View {
    @State private var vm = ProductViewModel()

    var body: some View {
        NavigationStack {
            Group {
                switch vm.state {
                case .loading:
                    ProgressView()

                case .error(let message):
                    VStack(spacing: 12) {
                        Text(message)
                            .foregroundStyle(.red)
                            .multilineTextAlignment(.center)
                        Button("Thử lại") {
                            Task { await vm.load() }
                        }
                        .buttonStyle(.borderedProminent)
                    }
                    .padding(24)

                case .success(let items):
                    List(items) { p in
                        ProductRow(p: p)
                    }
                }
            }
            .navigationTitle("Sản phẩm")
        }
        .task { await vm.load() }   // tải một lần khi màn hình hiện ra
    }
}

struct ProductRow: View {
    let p: Product

    var body: some View {
        HStack(spacing: 12) {
            AsyncImage(url: URL(string: p.image)) { image in
                image.resizable().scaledToFill()
            } placeholder: {
                Color.clear
            }
            .frame(width: 72, height: 72)
            .clipShape(.rect(cornerRadius: 8))

            VStack(alignment: .leading, spacing: 2) {
                Text(p.name)
                    .font(.headline)
                    .lineLimit(1)
                Text("Giá: \(p.price, specifier: "%.2f")")
                    .foregroundStyle(.tint)
                Text(p.description)
                    .font(.footnote)
                    .foregroundStyle(.secondary)
                    .lineLimit(2)
            }
        }
    }
}
