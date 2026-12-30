import SwiftUI

struct ProductListScreen: View {
    @State private var vm = ProductViewModel()
    @State private var showForm = false
    @State private var editing: Product?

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
                        ProductRow(p: p) {
                            Task { await vm.remove(id: p.id) }
                        }
                        .contentShape(.rect)
                        .onTapGesture { editing = p }
                    }
                }
            }
            .navigationTitle("Sản phẩm")
            .toolbar {
                Button("Thêm", systemImage: "plus") { showForm = true }
            }
            .overlay(alignment: .bottom) { messageBar }
        }
        .task { await vm.load() }   // tải một lần khi màn hình hiện ra
        .sheet(isPresented: $showForm) {
            ProductForm(initial: nil) { body in
                Task { await vm.add(body) }
            }
        }
        .sheet(item: $editing) { p in
            ProductForm(initial: p) { body in
                Task { await vm.edit(id: p.id, body) }
            }
        }
    }

    // Lời nhắn hiện 3 giây rồi tự mất
    @ViewBuilder private var messageBar: some View {
        if let message = vm.message {
            Text(message)
                .foregroundStyle(.white)
                .padding()
                .background(.black.opacity(0.8), in: .rect(cornerRadius: 12))
                .padding()
                .task(id: message) {
                    try? await Task.sleep(for: .seconds(3))
                    if !Task.isCancelled { vm.message = nil }
                }
        }
    }
}

struct ProductRow: View {
    let p: Product
    let onDelete: () -> Void

    var body: some View {
        HStack(spacing: 12) {
            AsyncImage(url: URL(string: p.image)) { phase in
                switch phase {
                case .success(let image):
                    image.resizable().scaledToFill()
                case .failure:
                    Color(red: 1, green: 0.8, blue: 0.82)   // địa chỉ ảnh hỏng
                default:
                    Color.gray.opacity(0.4)                 // đang tải
                }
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
            .frame(maxWidth: .infinity, alignment: .leading)

            Button("Xóa", systemImage: "trash", role: .destructive, action: onDelete)
                .labelStyle(.iconOnly)
                .buttonStyle(.borderless)
        }
    }
}
