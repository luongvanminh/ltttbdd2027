import Foundation

struct Push: Decodable {
    let id: Int
    let title: String
    let body: String
}

@MainActor
final class PushClient {
    private var loop: Task<Void, Never>?
    private var socket: URLSessionWebSocketTask?

    func connect() {
        guard loop == nil else { return }             // đang chạy rồi thì thôi
        loop = Task { await run() }
    }

    func close() {
        loop?.cancel()
        loop = nil
        socket?.cancel(with: .normalClosure, reason: nil)
        socket = nil
    }

    // Nối, nhận tin đến khi mất kết nối, chờ một lúc rồi nối lại
    private func run() async {
        var retry = 0
        while !Task.isCancelled {
            let last = UserDefaults.standard.integer(forKey: "lastPushId")  // tin cuối cùng đã nhận
            guard let url = URL(string: "ws://\(Config.server)/ws?last=\(last)") else { return }
            let current = URLSession.shared.webSocketTask(with: url)
            socket = current
            current.resume()
            do {
                while true {
                    let message = try await current.receive()
                    retry = 0
                    if case .string(let text) = message { receive(text) }
                }
            } catch {
                if Task.isCancelled { return }
                print("Mất kết nối:", error.localizedDescription)
            }
            let wait = min(30, 1 << min(retry, 5))    // 1, 2, 4 ... 30 giây
            retry += 1
            try? await Task.sleep(for: .seconds(wait))
        }
    }

    private func receive(_ text: String) {
        guard let push = try? JSONDecoder().decode(Push.self, from: Data(text.utf8)) else { return }
        UserDefaults.standard.set(push.id, forKey: "lastPushId")
        Notifications.show(id: "push-\(push.id)", title: push.title, body: push.body)
    }
}
