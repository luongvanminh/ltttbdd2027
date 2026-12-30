import Vapor

struct Push: Content {
    let id: Int
    let title: String
    let body: String
}

struct SendRequest: Content {
    let title: String
    let body: String
}

// actor: mỗi lúc chỉ một việc được chạm vào dữ liệu bên trong
actor Hub {
    private var nextId = 1
    private var history: [Push] = []                  // các tin đã gửi, để gửi bù
    private var sessions: [UUID: WebSocket] = [:]     // các điện thoại đang nối

    func create(title: String, body: String) -> Push {
        let push = Push(id: nextId, title: title, body: body)
        nextId += 1
        history.append(push)
        return push
    }

    func join(_ id: UUID, _ ws: WebSocket, last: Int) async {
        for push in history where push.id > last { await send(push, to: ws) }
        sessions[id] = ws
    }

    func leave(_ id: UUID) { sessions[id] = nil }

    func broadcast(_ push: Push) async -> Int {
        for ws in sessions.values { await send(push, to: ws) }
        return sessions.count
    }

    private func send(_ push: Push, to ws: WebSocket) async {
        guard let data = try? JSONEncoder().encode(push) else { return }
        try? await ws.send(String(decoding: data, as: UTF8.self))
    }
}

let apiKey = Environment.get("PUSH_KEY") ?? "dev-key"

@main
struct Server {
    static func main() async throws {
        let app = try await Application.make(.detect())
        app.http.server.configuration.hostname = "0.0.0.0"
        app.http.server.configuration.port = 8080
        let hub = Hub()

        app.webSocket("ws") { req, ws async in
            let id = UUID()
            ws.pingInterval = .seconds(15)
            ws.onClose.whenComplete { _ in Task { await hub.leave(id) } }
            await hub.join(id, ws, last: req.query[Int.self, at: "last"] ?? 0)
        }
        app.post("send") { req async throws -> String in
            guard req.headers.first(name: "X-Api-Key") == apiKey else { throw Abort(.unauthorized) }
            let body = try req.content.decode(SendRequest.self)
            guard body.title.count <= 80, body.body.count <= 300 else { throw Abort(.badRequest) }
            let push = await hub.create(title: body.title, body: body.body)
            let count = await hub.broadcast(push)
            return "sent to \(count) phone(s)"
        }

        try await app.execute()
        try await app.asyncShutdown()
    }
}
