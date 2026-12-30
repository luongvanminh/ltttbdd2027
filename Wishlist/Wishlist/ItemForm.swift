import SwiftUI

struct ItemForm: View {
    let initial: Item?                    // nil = thêm mới
    let onSave: (_ name: String, _ price: Double, _ note: String) -> Void
    let onCancel: () -> Void

    @State private var name: String
    @State private var price: String
    @State private var note: String
    @State private var submitted = false  // chỉ báo lỗi sau khi bấm Lưu

    init(
        initial: Item?,
        onSave: @escaping (_ name: String, _ price: Double, _ note: String) -> Void,
        onCancel: @escaping () -> Void
    ) {
        self.initial = initial
        self.onSave = onSave
        self.onCancel = onCancel
        _name = State(initialValue: initial?.name ?? "")
        _price = State(initialValue: initial.map { String(format: "%.0f", $0.price) } ?? "")
        _note = State(initialValue: initial?.note ?? "")
    }

    private var cleanName: String { name.trimmingCharacters(in: .whitespaces) }
    private var priceValue: Double { Double(price) ?? 0 }   // không phải số thì coi là 0
    private var nameError: Bool { cleanName.isEmpty }
    private var priceError: Bool { priceValue <= 0 }

    var body: some View {
        NavigationStack {
            Form {
                Section {
                    TextField("Tên", text: $name)
                    if submitted && nameError {
                        Text("Tên không được để trống").foregroundStyle(.red)
                    }
                    TextField("Giá (đ)", text: $price)
                        .keyboardType(.numberPad)
                    if submitted && priceError {
                        Text("Nhập số lớn hơn 0").foregroundStyle(.red)
                    }
                    TextField("Ghi chú (không bắt buộc)", text: $note)
                }
            }
            .navigationTitle(initial == nil ? "Thêm sản phẩm" : "Sửa sản phẩm")
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Hủy", action: onCancel)
                }
                ToolbarItem(placement: .confirmationAction) {
                    Button("Lưu", action: save)
                }
            }
        }
    }

    private func save() {
        submitted = true
        if !nameError && !priceError {
            onSave(cleanName, priceValue, note.trimmingCharacters(in: .whitespaces))
        }
    }
}
