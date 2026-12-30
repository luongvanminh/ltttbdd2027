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
