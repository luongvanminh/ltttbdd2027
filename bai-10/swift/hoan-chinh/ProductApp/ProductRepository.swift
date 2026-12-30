import Foundation

protocol ProductRepository {
    func load() async throws -> [Product]
    func create(_ body: ProductBody) async throws -> Product
    func update(id: String, _ body: ProductBody) async throws -> Product
    func delete(id: String) async throws
}

struct MockApiRepository: ProductRepository {
    let api = ProductApi()

    func load() async throws -> [Product] { try await api.getProducts() }
    func create(_ body: ProductBody) async throws -> Product { try await api.create(body) }
    func update(id: String, _ body: ProductBody) async throws -> Product { try await api.update(id: id, body) }
    func delete(id: String) async throws { _ = try await api.delete(id: id) }
}

struct DummyJsonRepository: ProductRepository {
    let api = DummyApi()

    func load() async throws -> [Product] {
        try await api.getProducts(limit: 30, skip: 0).products.map(\.product)
    }

    // DummyJSON lần nào cũng trả về id 195, nên đặt id tạm để không bị trùng
    func create(_ body: ProductBody) async throws -> Product {
        let saved = try await api.add(body.dummy).product
        return Product(
            id: "tam-\(UUID().uuidString)",
            name: saved.name,
            price: saved.price,
            description: saved.description,
            image: saved.image
        )
    }

    func update(id: String, _ body: ProductBody) async throws -> Product {
        try await api.update(id: id, body.dummy).product
    }

    func delete(id: String) async throws {
        _ = try await api.delete(id: id)
    }
}
