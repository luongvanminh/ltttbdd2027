import SwiftUI

struct RegisterScreen: View {
    let initial: Account?    // nil: đăng ký mới; khác nil: sửa thông tin
    let onSave: (Account) -> Void    // dữ liệu hợp lệ, yêu cầu lưu

    @State private var fullName: String
    @State private var gender: String
    @State private var email: String
    @State private var phone: String
    @State private var address: String

    // Giá trị ban đầu lấy từ initial (nếu có)
    init(initial: Account?, onSave: @escaping (Account) -> Void) {
        self.initial = initial
        self.onSave = onSave
        _fullName = State(initialValue: initial?.fullName ?? "")
        _gender = State(initialValue: initial?.gender ?? genders[0])
        _email = State(initialValue: initial?.email ?? "")
        _phone = State(initialValue: initial?.phone ?? "")
        _address = State(initialValue: initial?.address ?? "")
    }

    var body: some View {
        Form {
            Section("Personal") {
                FormField(label: "Full name", text: $fullName)
                // Chọn giới tính bằng nút phân đoạn
                Picker("Gender", selection: $gender) {
                    ForEach(genders, id: \.self) { item in
                        Text(item)
                    }
                }
                .pickerStyle(.segmented)
            }
            Section("Contact") {
                FormField(label: "Email", text: $email)
                    .keyboardType(.emailAddress)
                    .textInputAutocapitalization(.never)
                FormField(label: "Phone number", text: $phone)
                    .keyboardType(.phonePad)
                FormField(label: "Address", text: $address)
            }
        }
        .navigationTitle(initial == nil ? "Register" : "Update account")
        .navigationBarTitleDisplayMode(.inline)
    }
}

// Ô nhập dùng chung cho cả 4 ô văn bản
struct FormField: View {
    let label: String
    @Binding var text: String

    var body: some View {
        TextField(label, text: $text)
    }
}

#Preview {
    NavigationStack {
        RegisterScreen(initial: nil, onSave: { _ in })
    }
}
