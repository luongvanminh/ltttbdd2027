import SwiftUI

struct ProfileForm: View {
    let onSave: (Profile) -> Void
    @State private var name: String
    @State private var email: String
    @State private var phone: String
    // Chỉ báo lỗi sau khi người dùng bấm Save lần đầu
    @State private var submitted = false
    // Ô đang nhập: 0 là tên, 1 là email, 2 là điện thoại
    @FocusState private var focus: Int?

    init(profile: Profile, onSave: @escaping (Profile) -> Void) {
        self.onSave = onSave
        _name = State(initialValue: profile.name)
        _email = State(initialValue: profile.email)
        _phone = State(initialValue: profile.phone)
    }

    private var errors: [String?] {
        [nameError(name), emailError(email), phoneError(phone)]
    }

    var body: some View {
        Form {
            FormField(label: "Full name", text: $name, error: submitted ? errors[0] : nil)
                .focused($focus, equals: 0)
                .submitLabel(.next)
                .onSubmit { focus = 1 }
            FormField(label: "Email", text: $email, error: submitted ? errors[1] : nil)
                .keyboardType(.emailAddress)
                .textInputAutocapitalization(.never)
                .focused($focus, equals: 1)
                .submitLabel(.next)
                .onSubmit { focus = 2 }
            FormField(label: "Phone", text: $phone, error: submitted ? errors[2] : nil)
                .keyboardType(.numberPad)
                .focused($focus, equals: 2)
                .onChange(of: phone) {
                    phone = String(phone.filter(\.isNumber).prefix(10))
                }
            Button("Save") {
                submitted = true
                if errors.allSatisfy({ $0 == nil }) {
                    onSave(Profile(name: trim(name), email: trim(email), phone: phone))
                }
            }
        }
    }
}

struct FormField: View {
    let label: String
    @Binding var text: String
    let error: String?

    var body: some View {
        VStack(alignment: .leading) {
            Text(label)
                .font(.caption)
                .foregroundStyle(.secondary)
            TextField(label, text: $text)
                .autocorrectionDisabled()
            if let error {
                Text(error)
                    .font(.caption)
                    .foregroundStyle(.red)
            }
        }
    }
}

#Preview {
    ProfileForm(profile: sampleProfile, onSave: { _ in })
}
