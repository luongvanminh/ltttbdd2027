import BackgroundTasks
import Foundation

enum Uploader {
    static let taskId = "com.minhlv.Wishlist.upload"

    // Gửi từng lô 50 sự kiện, chỉ xóa sau khi server nhận
    static func upload() async {
        while true {
            let batch = await EventStore.shared.oldest(50)
            guard !batch.isEmpty, await send(batch) else { return }
            await EventStore.shared.remove(Set(batch.map(\.id)))
        }
    }

    private static func send(_ batch: [Event]) async -> Bool {
        guard let url = URL(string: "http://\(Config.server)/events"),
              let body = try? JSONEncoder().encode(batch) else { return false }
        var request = URLRequest(url: url)
        request.httpMethod = "POST"
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        do {
            let (_, response) = try await URLSession.shared.upload(for: request, from: body)
            return (response as? HTTPURLResponse)?.statusCode == 200
        } catch {
            return false                              // không có mạng: để lần sau
        }
    }

    // Xin iOS cho chạy nền sau ít nhất 15 phút. iOS tự chọn lúc chạy
    static func scheduleBackground() {
        let request = BGAppRefreshTaskRequest(identifier: taskId)
        request.earliestBeginDate = Date(timeIntervalSinceNow: 15 * 60)
        try? BGTaskScheduler.shared.submit(request)
    }
}
