import SwiftData
import SwiftUI

struct RegisterScreen: View {
    @Environment(AuthViewModel.self) private var auth
    @Environment(\.modelContext) private var context
    @State private var form = RegisterForm()
    @State private var showPassword = false

    var body: some View {
        Form {
            Section("Account") {
                TextField("Username", text: $form.username)
                    .textInputAutocapitalization(.never)
                    .autocorrectionDisabled()
                PasswordField(title: "Password", text: $form.password, isShown: showPassword)
                PasswordField(title: "Confirm password", text: $form.confirm, isShown: showPassword)
                Toggle("Show password", isOn: $showPassword)
            }
            Section("Personal information") {
                TextField("Full name", text: $form.fullName)
                Picker("Gender", selection: $form.gender) {
                    ForEach(["Male", "Female", "Other"], id: \.self) { Text($0) }
                }
                .pickerStyle(.segmented)
                DatePicker(
                    "Date of birth",
                    selection: birthDate,
                    in: ...Date.now,                // không chọn được ngày sau hôm nay
                    displayedComponents: .date
                )
            }
            Section("Contact") {
                TextField("Email", text: $form.email)
                    .keyboardType(.emailAddress)
                    .textInputAutocapitalization(.never)
                    .autocorrectionDisabled()
                TextField("Phone number", text: $form.phone)
                    .keyboardType(.phonePad)
                TextField("Address", text: $form.address)
            }
            if let message = auth.message {
                Text(message).foregroundStyle(.red)
            }
            Section {
                Button("Register") {
                    Task { await auth.register(form, in: context) }
                }
                .disabled(auth.isLoading)
            }
        }
        .navigationTitle("Register")
        .overlay {
            if auth.isLoading { ProgressView() }
        }
        // Vào hoặc rời màn hình này thì bỏ dòng lỗi cũ
        .onAppear { auth.message = nil }
        .onDisappear { auth.message = nil }
    }

    // Chưa chọn ngày sinh thì ô chọn ngày hiện ngày hôm nay
    private var birthDate: Binding<Date> {
        Binding(
            get: { form.birthDate ?? .now },
            set: { form.birthDate = $0 }
        )
    }
}
