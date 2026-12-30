import CommonCrypto
import Foundation

nonisolated enum PasswordHasher {
    private static let iterations: UInt32 = 120_000
    private static let keyLength = 20       // byte, bằng 160 bit

    // Chuỗi ngẫu nhiên, mỗi người dùng một chuỗi khác nhau
    static func newSalt() -> String {
        let bytes = (0..<16).map { _ in UInt8.random(in: 0...255) }
        return Data(bytes).base64EncodedString()
    }

    static func hash(_ password: String, salt: String) -> String {
        let saltBytes = [UInt8](Data(base64Encoded: salt) ?? Data())
        var key = [UInt8](repeating: 0, count: keyLength)
        CCKeyDerivationPBKDF(
            CCPBKDFAlgorithm(kCCPBKDF2),
            password, password.utf8.count,
            saltBytes, saltBytes.count,
            CCPseudoRandomAlgorithm(kCCPRFHmacAlgSHA1),
            iterations,
            &key, key.count
        )
        return Data(key).base64EncodedString()
    }

    static func verify(_ password: String, salt: String, expectedHash: String) -> Bool {
        hash(password, salt: salt) == expectedHash
    }
}
