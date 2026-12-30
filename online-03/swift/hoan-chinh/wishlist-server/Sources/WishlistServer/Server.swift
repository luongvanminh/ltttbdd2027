import SQLiteNIO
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

struct EventDto: Content {
    let id: String
    let name: String
    let param: String?
    let time: Int
    let installId: String
}

func openDatabase() async throws -> SQLiteConnection {
    let db = try await SQLiteConnection.open(storage: .file(path: "track.db"))
    _ = try await db.query("""
        CREATE TABLE IF NOT EXISTS events(
        id TEXT PRIMARY KEY, name TEXT, param TEXT,
        time INTEGER, installId TEXT)
        """)
    return db
}

func esc(_ s: String) -> String {
    s.replacingOccurrences(of: "&", with: "&amp;")
        .replacingOccurrences(of: "<", with: "&lt;")
        .replacingOccurrences(of: ">", with: "&gt;")
}

let apiKey = Environment.get("PUSH_KEY") ?? "dev-key"

@main
struct Server {
    static func main() async throws {
        let app = try await Application.make(.detect())
        app.http.server.configuration.hostname = "0.0.0.0"
        app.http.server.configuration.port = 8080
        app.routes.defaultMaxBodySize = "1mb"         // một lô sự kiện có thể dài
        let hub = Hub()
        let db = try await openDatabase()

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
        app.post("events") { req async throws -> String in
            let list = try req.content.decode([EventDto].self)
            guard list.count <= 200 else { throw Abort(.badRequest) }  // giới hạn kích thước lô
            for e in list {
                _ = try await db.query("INSERT OR IGNORE INTO events VALUES (?,?,?,?,?)", [
                    .text(String(e.id.prefix(64))), .text(String(e.name.prefix(40))),
                    e.param.map { .text(String($0.prefix(100))) } ?? .null,
                    .integer(e.time), .text(String(e.installId.prefix(64)))
                ])
            }
            return "ok"
        }
        app.get("stats") { _ async throws -> Response in
            let rows = try await db.query("""
                SELECT name, COUNT(*) AS n, COUNT(DISTINCT installId) AS users
                FROM events GROUP BY name ORDER BY n DESC
                """)
            let lines = rows.map { row in
                "<tr><td>\(esc(row.column("name")?.string ?? ""))</td>"
                    + "<td>\(row.column("n")?.integer ?? 0)</td>"
                    + "<td>\(row.column("users")?.integer ?? 0)</td></tr>"
            }.joined()
            let page = "<h1>Events</h1><table border=1>"
                + "<tr><th>Event</th><th>Count</th><th>Users</th></tr>\(lines)</table>"
            return Response(headers: ["Content-Type": "text/html; charset=utf-8"], body: .init(string: page))
        }

        try await app.execute()
        try await db.close()
        try await app.asyncShutdown()
    }
}
