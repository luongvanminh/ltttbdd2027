import CommonCrypto
import Foundation

nonisolated enum PasswordHasher {
    private static let iterations: UInt32 = 120_000

    // Chuỗi ngẫu nhiên, mỗi tài khoản một chuỗi khác nhau
    static func newSalt() -> String {
        let bytes = (0..<16).map { _ in UInt8.random(in: 0...255) }
        return Data(bytes).base64EncodedString()
    }

    // @concurrent: tính ở luồng nền để màn hình không bị khựng
    @concurrent
    static func hash(_ password: String, salt: String) async -> String {
        let saltBytes = [UInt8](Data(base64Encoded: salt) ?? Data())
        var key = [UInt8](repeating: 0, count: 32)
        CCKeyDerivationPBKDF(
            CCPBKDFAlgorithm(kCCPBKDF2),
            password, password.utf8.count,
            saltBytes, saltBytes.count,
            CCPseudoRandomAlgorithm(kCCPRFHmacAlgSHA256),
            iterations,
            &key, key.count
        )
        return Data(key).base64EncodedString()
    }
}
