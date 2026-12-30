import Foundation

func describe(_ error: any Error) -> String {
    switch error {
    case let e as HTTPError:
        "Máy chủ trả về lỗi \(e.code)"
    case is URLError:
        "Không kết nối được mạng. Kiểm tra Internet rồi thử lại."
    case is DecodingError:
        "Dữ liệu từ máy chủ không đúng định dạng."
    default:
        error.localizedDescription
    }
}
