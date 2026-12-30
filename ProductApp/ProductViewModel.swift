import Observation

enum UiState {
    case loading
    case success([Product])
    case error(String)
}

@MainActor
@Observable
final class ProductViewModel {
    // private(set): màn hình chỉ được đọc state, không được sửa
    private(set) var state = UiState.loading

    private let repo: any ProductRepository = MockApiRepository()

    func load() async {
        state = .loading
        do {
            state = .success(try await repo.load())
        } catch {
            state = .error(describe(error))
        }
    }
}
