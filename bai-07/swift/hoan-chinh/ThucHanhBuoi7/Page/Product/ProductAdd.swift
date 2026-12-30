import PhotosUI
import SwiftUI

struct ProductAdd: View {
    let product: ProductModel?          // nil: thêm mới

    @Environment(ProductViewModel.self) private var productViewModel
    @Environment(CategoryViewModel.self) private var categoryViewModel
    @Environment(\.dismiss) private var dismiss
    @State private var name: String
    @State private var price: String
    @State private var link: String                 // link hoặc tên file của hình
    @State private var savedPath: String?           // hình đã lưu trong máy, nil: không có
    @State private var desc: String
    @State private var catId: Int?
    @State private var error: String?
    @State private var photo: PhotosPickerItem?     // hình vừa chọn trong thư viện ảnh

    // Điền sẵn dữ liệu cũ khi sửa
    init(product: ProductModel?) {
        self.product = product
        _name = State(initialValue: product?.name ?? "")
        _price = State(initialValue: product.map { "\($0.price)" } ?? "")
        let img = product?.img ?? ""
        let isSaved = img.hasPrefix(ImageStorage.folder)
        _savedPath = State(initialValue: isSaved ? img : nil)
        _link = State(initialValue: isSaved ? "" : img)
        _desc = State(initialValue: product?.desc ?? "")
        _catId = State(initialValue: product?.catId)
    }

    var body: some View {
        NavigationStack {
            Form {
                Section {
                    TextField("Enter product name", text: $name)
                    TextField("Enter product price", text: $price)
                        .keyboardType(.numberPad)
                }
                imageSection
                Section {
                    TextField("Enter product description", text: $desc, axis: .vertical)
                        .lineLimit(4, reservesSpace: true)
                    categoryPicker
                }
                Section {
                    if let error {
                        Text(error).foregroundStyle(.red)
                    }
                    Button("Save", action: save)
                        .frame(maxWidth: .infinity)
                }
            }
            .navigationTitle(product == nil ? "Add New Product" : "Update Product")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close", systemImage: "xmark") { dismiss() }
                }
            }
            .onChange(of: photo) { _, newPhoto in
                if let newPhoto { savePhoto(newPhoto) }
            }
        }
    }

    // Hình đang dùng: ưu tiên hình đã lưu trong máy, không có thì lấy link
    private var img: String { savedPath ?? link }

    // Xem trước hình, nút chọn hình và ô nhập link
    private var imageSection: some View {
        Section {
            ProductImage(img: img)
                .frame(maxWidth: .infinity)
                .frame(height: 160)
            HStack {
                PhotosPicker(selection: $photo, matching: .images) {
                    Label("Choose image", systemImage: "photo")
                }
                Spacer()
                Button("Remove image") {
                    savedPath = nil
                    link = ""
                    photo = nil
                }
                .disabled(img.isEmpty)
            }
            .buttonStyle(.borderless)       // để bấm đúng từng nút trong một dòng
            TextField("Or enter image URL", text: $link)
                .keyboardType(.URL)
                .textInputAutocapitalization(.never)
                .autocorrectionDisabled()
                .onChange(of: link) {
                    if !link.isEmpty { savedPath = nil }    // nhập link thì bỏ hình đã chọn
                }
        }
    }

    // Danh sách thả xuống gồm các danh mục đã có
    private var categoryPicker: some View {
        Picker("Category ID", selection: $catId) {
            Text("Select category").tag(Int?.none)
            ForEach(categoryViewModel.categories ?? []) { category in
                Text("\(category.id ?? 0) - \(category.name)").tag(category.id)
            }
        }
        .onChange(of: catId) { error = nil }
    }

    private func savePhoto(_ photo: PhotosPickerItem) {
        Task {
            if let data = try? await photo.loadTransferable(type: Data.self),
               let path = ImageStorage.save(data) {
                savedPath = path
                link = ""
            } else {
                error = "Cannot read the image"
            }
        }
    }

    private func save() {
        // Danh mục có thể đã bị xóa nên phải tìm lại trong danh sách
        let categories = categoryViewModel.categories ?? []
        guard let selectedId = categories.first(where: { $0.id == catId })?.id else {
            error = "Please select a category"
            return
        }
        productViewModel.save(ProductModel(
            id: product?.id,
            name: name,
            price: Int(price) ?? 0,
            img: img.trimmingCharacters(in: .whitespaces),
            desc: desc,
            catId: selectedId
        ))
        dismiss()
    }
}

#Preview {
    ProductAdd(product: nil)
        .environment(ProductViewModel())
        .environment(CategoryViewModel())
}
