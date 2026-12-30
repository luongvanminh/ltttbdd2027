import Foundation

nonisolated struct ProductProvider {
    // @concurrent: việc đọc file chạy ở luồng khác, giao diện không bị đứng
    @concurrent
    func loadData() async throws -> [Product] {
        guard let url = Bundle.main.url(forResource: "productlist", withExtension: "json") else {
            throw CocoaError(.fileNoSuchFile)
        }
        let data = try Data(contentsOf: url)
        return try JSONDecoder().decode(ProductResponse.self, from: data).data
    }
}
