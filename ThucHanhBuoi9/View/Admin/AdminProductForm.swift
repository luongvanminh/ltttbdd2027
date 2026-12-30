import PhotosUI
import SwiftData
import SwiftUI

struct AdminProductForm: View {
    let product: ProductModel?    // nil: thêm mới
    @Query(sort: \CategoryModel.name) private var categories: [CategoryModel]
    @Environment(\.modelContext) private var context
    @Environment(\.dismiss) private var dismiss
    @State private var name: String
    @State private var price: String
    @State private var stock: String
    @State private var img: String     // tên file trong máy
    @State private var link: String    // link trên mạng
    @State private var desc: String
    @State private var category: CategoryModel?
    @State private var photo: PhotosPickerItem?    // hình vừa chọn trong máy
    @State private var error: String?

    init(product: ProductModel?) {
        self.product = product
        _name = State(initialValue: product?.name ?? "")
        _price = State(initialValue: product.map { String($0.price) } ?? "")
        _stock = State(initialValue: product.map { String($0.stock) } ?? "")
        let oldImage = product?.img ?? ""
        let isLink = oldImage.hasPrefix("http")
        _img = State(initialValue: isLink ? "" : oldImage)
        _link = State(initialValue: isLink ? oldImage : "")
        _desc = State(initialValue: product?.desc ?? "")
        _category = State(initialValue: product?.category)
    }

    var body: some View {
        NavigationStack {
            Form {
                Section("Product") {
                    TextField("Enter product name", text: $name)
                    TextField("Enter product price", text: $price)
                        .keyboardType(.numberPad)
                    TextField("Enter stock quantity", text: $stock)
                        .keyboardType(.numberPad)
                    Picker("Category", selection: $category) {
                        Text("Select category").tag(nil as CategoryModel?)
                        ForEach(categories) { item in
                            Text(item.name).tag(item as CategoryModel?)
                        }
                    }
                }
                Section("Image") {
                    ProductImage(img: finalImage)
                        .frame(maxWidth: .infinity)
                        .frame(height: 160)
                    PhotosPicker("Choose image", selection: $photo, matching: .images)
                    Button("Remove image", role: .destructive) {
                        img = ""
                        link = ""
                    }
                    .disabled(finalImage.isEmpty)
                    TextField("Or enter image URL", text: $link)
                        .keyboardType(.URL)
                        .textInputAutocapitalization(.never)
                }
                Section("Description") {
                    TextField("Enter product description", text: $desc, axis: .vertical)
                        .lineLimit(4, reservesSpace: true)
                }
                if let error {
                    Text(error).foregroundStyle(.red)
                }
            }
            .navigationTitle(product == nil ? "Add New Product" : "Update Product")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .cancellationAction) {
                    Button("Close") { dismiss() }
                }
                ToolbarItem(placement: .confirmationAction) {
                    Button("Save") { save() }
                }
            }
            .onChange(of: photo) { loadPhoto() }
        }
    }

    // Có nhập link thì dùng link, không thì dùng hình trong máy
    private var finalImage: String {
        link.isEmpty ? img : link
    }

    private func loadPhoto() {
        guard let photo else { return }
        Task {
            if let data = try? await photo.loadTransferable(type: Data.self),
               let file = ImageStorage.save(data) {
                img = file
                link = ""
            } else {
                error = "Cannot read the image"
            }
        }
    }

    private func save() {
        let cleanName = name.trimmingCharacters(in: .whitespaces)
        guard !cleanName.isEmpty else {
            error = "Please enter product name"
            return
        }
        guard let priceNumber = Int(price), priceNumber >= 0 else {
            error = "Price must be a whole number (0 or more)"
            return
        }
        guard let stockNumber = Int(stock), stockNumber >= 0 else {
            error = "Stock must be a whole number (0 or more)"
            return
        }
        guard let category else {
            error = "Please select a category"
            return
        }
        if let product {
            product.name = cleanName
            product.price = priceNumber
            product.stock = stockNumber
            product.img = finalImage
            product.desc = desc
            product.category = category
        } else {
            context.insert(ProductModel(
                name: cleanName, price: priceNumber, img: finalImage,
                desc: desc, stock: stockNumber, category: category
            ))
        }
        try? context.save()
        dismiss()
    }
}
