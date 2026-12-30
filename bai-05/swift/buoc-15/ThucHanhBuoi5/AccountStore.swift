import Foundation

// Lưu và đọc tài khoản bằng UserDefaults
struct AccountStore {
    private let prefs = UserDefaults.standard

    private let keyName = "full_name"
    private let keyGender = "gender"
    private let keyBirth = "birth_date"
    private let keyEmail = "email"
    private let keyPhone = "phone"
    private let keyAddress = "address"

    // Ghi từng trường
    func save(_ account: Account) {
        prefs.set(account.fullName, forKey: keyName)
        prefs.set(account.gender, forKey: keyGender)
        prefs.set(account.birthDate, forKey: keyBirth)
        prefs.set(account.email, forKey: keyEmail)
        prefs.set(account.phone, forKey: keyPhone)
        prefs.set(account.address, forKey: keyAddress)
    }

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
