import Foundation

struct Event: Codable, Sendable {
    var id = UUID().uuidString
    var name: String
    var param: String?
    var time = Int(Date().timeIntervalSince1970 * 1000)
    var installId: String
}

// actor: các lần đọc, ghi file xếp hàng lần lượt, không giẫm lên nhau
actor EventStore {
    static let shared = EventStore()
    private let file = URL.documentsDirectory.appending(path: "events.json")

    func add(_ event: Event) { write(read() + [event]) }
    func oldest(_ n: Int) -> [Event] { Array(read().prefix(n)) }
    func remove(_ ids: Set<String>) { write(read().filter { !ids.contains($0.id) }) }
    func clear() { try? FileManager.default.removeItem(at: file) }

    private func read() -> [Event] {
        guard let data = try? Data(contentsOf: file) else { return [] }
        return (try? JSONDecoder().decode([Event].self, from: data)) ?? []
    }

    private func write(_ list: [Event]) {
        try? JSONEncoder().encode(list).write(to: file, options: .atomic)
    }
}

enum Tracker {
    static func log(_ name: String, _ param: String? = nil) {
        guard Settings.trackingAllowed else { return }  // chưa đồng ý: không ghi gì
        let event = Event(name: name, param: param, installId: Settings.installId)
        Task { await EventStore.shared.add(event) }
    }

    static func setAllowed(_ on: Bool) {
        Settings.trackingAllowed = on
        if !on { Task { await EventStore.shared.clear() } }  // tắt: xóa sự kiện đang chờ gửi
    }
}
