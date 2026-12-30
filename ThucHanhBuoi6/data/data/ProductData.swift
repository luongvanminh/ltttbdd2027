import Foundation

struct ReadData {
    func loadData() async throws -> [ProductModel] {
        guard let url = Bundle.main.url(forResource: "productlist", withExtension: "json") else {
            throw CocoaError(.fileNoSuchFile)
        }
        let text = try Data(contentsOf: url)
        return try JSONDecoder().decode(ProductResponse.self, from: text).data
    }
}
