import Foundation

nonisolated struct CategoryProvider {
    // @concurrent: việc đọc file chạy ở luồng khác, giao diện không bị đứng
    @concurrent
    func loadData() async throws -> [Category] {
        guard let url = Bundle.main.url(forResource: "categorylist", withExtension: "json") else {
            throw CocoaError(.fileNoSuchFile)
        }
        let data = try Data(contentsOf: url)
        return try JSONDecoder().decode(CategoryResponse.self, from: data).data
    }
}
