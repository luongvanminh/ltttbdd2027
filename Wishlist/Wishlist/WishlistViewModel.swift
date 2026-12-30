import Observation

@MainActor
@Observable
final class WishlistViewModel {
    private(set) var items: [Item] = []
    private let store = WishlistStore()

    init() {
        items = store.load()
    }

    func nextId() -> Int { (items.map { $0.id }.max() ?? 0) + 1 }

    func upsert(_ item: Item) {           // thêm mới hoặc cập nhật theo id
        if let index = items.firstIndex(where: { $0.id == item.id }) {
            items[index] = item
        } else {
            items.append(item)
        }
        persist()
    }

    func toggleBought(_ item: Item) {
        var copy = item
        copy.bought.toggle()
        upsert(copy)
    }

    func delete(_ item: Item) {
        items.removeAll { $0.id == item.id }
        persist()
    }

    private func persist() {
        store.save(items)
    }
}
