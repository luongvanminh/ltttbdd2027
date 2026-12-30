import Foundation

// Máy chủ có trả lời, nhưng mã trả lời nằm ngoài khoảng 200 đến 299
struct HTTPError: Error {
    let code: Int
}

struct APIClient {
    let baseURL: URL

    // Thay xxxxxxxx bằng mã trong địa chỉ MockAPI của bạn
    static let mock = APIClient(baseURL: URL(string: "https://xxxxxxxx.mockapi.io/api/v1/")!)
    static let dummy = APIClient(baseURL: URL(string: "https://dummyjson.com/")!)

    // Gửi một yêu cầu, chờ trả lời, rồi đổi JSON thành kiểu T
    func send<T: Decodable>(
        _ method: String,
        _ path: String,
        query: [URLQueryItem] = [],
        body: (any Encodable)? = nil
    ) async throws -> T {
        var url = baseURL.appending(path: path)
        if !query.isEmpty { url.append(queryItems: query) }

        var request = URLRequest(url: url)
        request.httpMethod = method
        if let body {
            request.httpBody = try JSONEncoder().encode(body)
            request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        }

        print("-->", method, url)
        let (data, response) = try await URLSession.shared.data(for: request)
        let code = (response as? HTTPURLResponse)?.statusCode ?? 0
        print("<--", code, String(decoding: data, as: UTF8.self))

        guard (200...299).contains(code) else { throw HTTPError(code: code) }
        return try JSONDecoder().decode(T.self, from: data)
    }
}
