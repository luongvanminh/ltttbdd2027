import Foundation

struct DummyApi {
    let client = APIClient.dummy

    func getProducts(limit: Int, skip: Int) async throws -> DummyList {
        try await client.send("GET", "products", query: [
            URLQueryItem(name: "limit", value: String(limit)),
            URLQueryItem(name: "skip", value: String(skip))
        ])
    }

    func search(_ q: String) async throws -> DummyList {
        try await client.send("GET", "products/search", query: [URLQueryItem(name: "q", value: q)])
    }

    func add(_ body: DummyBody) async throws -> DummyProduct {
        try await client.send("POST", "products/add", body: body)
    }

    func update(id: String, _ body: DummyBody) async throws -> DummyProduct {
        try await client.send("PUT", "products/\(id)", body: body)
    }

    func delete(id: String) async throws -> DummyProduct {
        try await client.send("DELETE", "products/\(id)")
    }
}
