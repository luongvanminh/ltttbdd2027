struct ProductApi {
    let client = APIClient.mock

    func getProducts() async throws -> [Product] {
        try await client.send("GET", "products")
    }

    func getProduct(id: String) async throws -> Product {
        try await client.send("GET", "products/\(id)")
    }

    func create(_ body: ProductBody) async throws -> Product {
        try await client.send("POST", "products", body: body)
    }

    func update(id: String, _ body: ProductBody) async throws -> Product {
        try await client.send("PUT", "products/\(id)", body: body)
    }

    func delete(id: String) async throws -> Product {
        try await client.send("DELETE", "products/\(id)")
    }
}
