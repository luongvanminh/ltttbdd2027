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

    private let repo: any ProductRepository = DummyJsonRepository()

    func load() async {
        state = .loading
        do {
            state = .success(try await repo.load())
        } catch {
            state = .error(describe(error))
        }
    }

    // Lời nhắn ngắn cho người dùng, hiện ở cuối màn hình
    var message: String?

    // Sửa danh sách đang hiển thị, chỉ khi đang ở trạng thái success
    private func change(_ edit: (inout [Product]) -> Void) {
        guard case .success(var items) = state else { return }
        edit(&items)
        state = .success(items)
    }

    func add(_ body: ProductBody) async {
        do {
            let created = try await repo.create(body)
            change { $0.append(created) }
            message = "Đã thêm \(created.name)"
        } catch {
            message = describe(error)
        }
    }

    func edit(id: String, _ body: ProductBody) async {
        do {
            let saved = try await repo.update(id: id, body)
            change { items in
                if let i = items.firstIndex(where: { $0.id == id }) { items[i] = saved }
            }
            message = "Đã cập nhật"
        } catch {
            message = describe(error)
        }
    }

    func remove(id: String) async {
        do {
            try await repo.delete(id: id)
            change { items in items.removeAll { $0.id == id } }
            message = "Đã xóa"
        } catch {
            message = describe(error)
        }
    }
}
