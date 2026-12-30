import Foundation
import Observation

// Lưu và đọc tài khoản bằng file account.json
@MainActor
@Observable
class AccountStore {
    // Màn hình nào dùng account thì tự vẽ lại khi giá trị này đổi
    private(set) var account: Account?

    private let fileURL = URL.documentsDirectory.appending(path: "account.json")

    // Đọc file ở luồng nền. Chưa có file thì thử lấy dữ liệu cũ trong UserDefaults.
    func load() async {
        let url = fileURL
        let data = await Task.detached { try? Data(contentsOf: url) }.value
        if let data {
            account = try? JSONDecoder().decode(Account.self, from: data)
        } else if let oldAccount = OldAccountStore().load(), await save(oldAccount) {
            OldAccountStore().delete()
        }
    }

    // Ghi xong mới đổi account; trả về true nếu ghi được
    @discardableResult
    func save(_ newAccount: Account) async -> Bool {
        guard let data = try? JSONEncoder().encode(newAccount) else { return false }
        let url = fileURL
        let saved = await Task.detached { (try? data.write(to: url, options: .atomic)) != nil }.value
        if saved { account = newAccount }
        return saved
    }

    // Xóa file rồi mới đổi account
    func delete() async {
        let url = fileURL
        await Task.detached { try? FileManager.default.removeItem(at: url) }.value
        account = nil
    }
}

// Cách lưu cũ bằng UserDefaults, chỉ còn dùng để chuyển dữ liệu
struct OldAccountStore {
    private let prefs = UserDefaults.standard

    private let keyName = "full_name"
    private let keyGender = "gender"
    private let keyBirth = "birth_date"
    private let keyEmail = "email"
    private let keyPhone = "phone"
    private let keyAddress = "address"

    // Đọc lại; trả về nil nếu chưa có tài khoản
    func load() -> Account? {
        guard let name = prefs.string(forKey: keyName),
              let birthDate = prefs.object(forKey: keyBirth) as? Date else { return nil }
        return Account(
            fullName: name,
            gender: prefs.string(forKey: keyGender) ?? "Other",
            birthDate: birthDate,
            email: prefs.string(forKey: keyEmail) ?? "",
            phone: prefs.string(forKey: keyPhone) ?? "",
            address: prefs.string(forKey: keyAddress) ?? ""
        )
    }

    // Xóa toàn bộ dữ liệu của tài khoản
    func delete() {
        for key in [keyName, keyGender, keyBirth, keyEmail, keyPhone, keyAddress] {
            prefs.removeObject(forKey: key)
        }
    }
}
