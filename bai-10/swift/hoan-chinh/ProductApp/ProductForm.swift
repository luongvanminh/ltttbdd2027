import SwiftUI

struct ProductForm: View {
    let initial: Product?   // nil là thêm mới, có giá trị là sửa
    let onSave: (ProductBody) -> Void

    @Environment(\.dismiss) private var dismiss
    @State private var name: String
    @State private var price: String
    @State private var desc: String

    init(initial: Product?, onSave: @escaping (ProductBody) -> Void) {
        self.initial = initial
        self.onSave = onSave
        _name = State(initialValue: initial?.name ?? "")
        _price = State(initialValue: initial.map { String($0.price) } ?? "")
        _desc = State(initialValue: initial?.description ?? "")
    }

    // nil nếu ô giá không phải là số, hoặc là số âm
    private var priceValue: Double? {
        guard let value = Double(price), value >= 0 else { return nil }
        return value
    }

    private var valid: Bool {
        !name.trimmingCharacters(in: .whitespaces).isEmpty && priceValue != nil
    }

    var body: some View {
        NavigationStack {
            Form {
                TextField("Tên", text: $name)
                TextField("Giá", text: $price)
                    .keyboardType(.decimalPad)
                TextField("Mô tả", text: $desc, axis: .vertical)
            }
            .navigationTitle(initial == nil ? "Thêm sản phẩm" : "Sửa sản phẩm")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Hủy") { dismiss() }
                }
                ToolbarItem(placement: .confirmationAction) {
                    Button("Lưu", action: save)
                        .disabled(!valid)
                }
            }
        }
    }

    private func save() {
        onSave(
            ProductBody(
                name: name.trimmingCharacters(in: .whitespaces),
                price: priceValue ?? 0,
                description: desc.trimmingCharacters(in: .whitespaces),
                image: initial?.image
                    ?? "https://ltttbdd2027.luongvanminh2024.workers.dev/hinh/nike_0\(Int.random(in: 1...9)).jpg"
            )
        )
        dismiss()
    }
}

#Preview {
    ProductForm(initial: nil) { _ in }
}
