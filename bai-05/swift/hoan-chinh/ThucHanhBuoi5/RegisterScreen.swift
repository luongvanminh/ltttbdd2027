import SwiftUI

struct RegisterScreen: View {
    let initial: Account?    // nil: đăng ký mới; khác nil: sửa thông tin
    let onSave: (Account) -> Void    // dữ liệu hợp lệ, yêu cầu lưu

    @State private var fullName: String
    @State private var gender: String
    @State private var birthDate: Date?
    @State private var email: String
    @State private var phone: String
    @State private var address: String
    @State private var showDatePicker = false
    // false: chưa bấm Save, chưa hiện lỗi; true: hiện lỗi của các ô chưa hợp lệ
    @State private var submitted = false

    // Giá trị ban đầu lấy từ initial (nếu có)
    init(initial: Account?, onSave: @escaping (Account) -> Void) {
        self.initial = initial
        self.onSave = onSave
        _fullName = State(initialValue: initial?.fullName ?? "")
        _gender = State(initialValue: initial?.gender ?? genders[0])
        _birthDate = State(initialValue: initial?.birthDate)
        _email = State(initialValue: initial?.email ?? "")
        _phone = State(initialValue: initial?.phone ?? "")
        _address = State(initialValue: initial?.address ?? "")
    }

    // Kiểm tra từng trường, nil nghĩa là hợp lệ
    private var nameError: String? {
        trim(fullName).isEmpty ? "Please enter your full name" : nil
    }
    private var dateError: String? {
        birthDate == nil ? "Please select your date of birth" : nil
    }
    private var emailError: String? {
        matches(email, "^[^@ ]+@[^@ ]+[.][^@ ]+$") ? nil : "Invalid email"
    }
    private var phoneError: String? {
        matches(phone, "^0[0-9]{9}$") ? nil : "Phone must have 10 digits and start with 0"
    }
    private var addressError: String? {
        trim(address).isEmpty ? "Please enter your address" : nil
    }

    var body: some View {
        Form {
            Section("Personal") {
                FormField(label: "Full name", text: $fullName, error: nameError, showError: submitted)
                // Chọn giới tính bằng nút phân đoạn
                Picker("Gender", selection: $gender) {
                    ForEach(genders, id: \.self) { item in
                        Text(item)
                    }
                }
                .pickerStyle(.segmented)
                // Chọn ngày sinh bằng tấm trượt
                Button(dateLabel) { showDatePicker = true }
                if submitted, let dateError {
                    ErrorText(text: dateError)
                }
            }
            Section("Contact") {
                FormField(label: "Email", text: $email, error: emailError, showError: submitted)
                    .keyboardType(.emailAddress)
                    .textInputAutocapitalization(.never)
                FormField(label: "Phone number", text: $phone, error: phoneError, showError: submitted)
                    .keyboardType(.phonePad)
                FormField(label: "Address", text: $address, error: addressError, showError: submitted)
            }
            Button("Save", action: save)
                .frame(maxWidth: .infinity)
        }
        .navigationTitle(initial == nil ? "Register" : "Update account")
        .navigationBarTitleDisplayMode(.inline)
        .sheet(isPresented: $showDatePicker) {
            BirthDateSheet(initial: birthDate, onSelect: { birthDate = $0 })
        }
    }

    // Chữ trên nút đổi theo ngày đã chọn
    private var dateLabel: String {
        guard let birthDate else { return "Select date of birth" }
        return "Date of birth: \(formatDate(birthDate))"
    }

    private func save() {
        submitted = true
        let valid = [nameError, dateError, emailError, phoneError, addressError].allSatisfy { $0 == nil }
        guard valid, let birthDate else { return }
        onSave(Account(
            fullName: trim(fullName), gender: gender, birthDate: birthDate,
            email: trim(email), phone: trim(phone), address: trim(address)
        ))
    }

    // Bỏ khoảng trắng ở đầu và cuối
    private func trim(_ text: String) -> String {
        text.trimmingCharacters(in: .whitespacesAndNewlines)
    }

    // Chữ có đúng mẫu hay không
    private func matches(_ text: String, _ pattern: String) -> Bool {
        trim(text).range(of: pattern, options: .regularExpression) != nil
    }
}

// Ô nhập kèm dòng báo lỗi, dùng chung cho cả 4 ô văn bản
struct FormField: View {
    let label: String
    @Binding var text: String
    let error: String?    // nil: hợp lệ
    let showError: Bool    // có hiện lỗi hay chưa

    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            TextField(label, text: $text)
            if showError, let error {
                ErrorText(text: error)
            }
        }
    }
}

// Dòng báo lỗi màu đỏ
struct ErrorText: View {
    let text: String

    var body: some View {
        Text(text)
            .font(.caption)
            .foregroundStyle(.red)
    }
}

// Tấm trượt chọn ngày sinh
struct BirthDateSheet: View {
    let onSelect: (Date) -> Void
    @State private var date: Date
    @Environment(\.dismiss) private var dismiss    // hàm đóng tấm trượt

    init(initial: Date?, onSelect: @escaping (Date) -> Void) {
        self.onSelect = onSelect
        // Mặc định là 01/01/2000
        let defaultDate = DateComponents(calendar: .current, year: 2000, month: 1, day: 1).date
        _date = State(initialValue: initial ?? defaultDate ?? .now)
    }

    var body: some View {
        NavigationStack {
            // Chỉ cho chọn ngày từ trước đến hôm nay
            DatePicker("Date of birth", selection: $date, in: ...Date.now, displayedComponents: .date)
                .datePickerStyle(.graphical)
                .padding()
                .navigationTitle("Date of birth")
                .navigationBarTitleDisplayMode(.inline)
                .toolbar {
                    ToolbarItem(placement: .cancellationAction) {
                        Button("Cancel") { dismiss() }
                    }
                    ToolbarItem(placement: .confirmationAction) {
                        Button("Done") {
                            onSelect(date)
                            dismiss()
                        }
                    }
                }
        }
        .presentationDetents([.height(480)])    // chiều cao của tấm trượt
    }
}

#Preview {
    NavigationStack {
        RegisterScreen(initial: nil, onSave: { _ in })
    }
}
