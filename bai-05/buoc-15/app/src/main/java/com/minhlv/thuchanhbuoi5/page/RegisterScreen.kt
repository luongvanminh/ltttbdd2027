@file:OptIn(ExperimentalMaterial3Api::class)

package com.minhlv.thuchanhbuoi5.page

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi5.data.model.Account
import com.minhlv.thuchanhbuoi5.data.model.GENDERS
import com.minhlv.thuchanhbuoi5.data.model.formatDate
import java.util.Calendar

@Composable
fun RegisterScreen(
    initial: Account?,               // null: đăng ký mới; khác null: sửa thông tin
    onBack: () -> Unit,              // bấm mũi tên quay lại
    onSave: (Account) -> Unit        // dữ liệu hợp lệ, yêu cầu lưu
) {
    val isEdit = initial != null

    // Giá trị ban đầu lấy từ initial (nếu có)
    // rememberSaveable giữ lại dữ liệu khi xoay màn hình
    var fullName by rememberSaveable { mutableStateOf(initial?.fullName ?: "") }
    var gender by rememberSaveable {
        mutableStateOf(initial?.gender ?: GENDERS.first())
    }
    var birthDate by rememberSaveable { mutableStateOf<Long?>(initial?.birthDate) }
    var email by rememberSaveable { mutableStateOf(initial?.email ?: "") }
    var phone by rememberSaveable { mutableStateOf(initial?.phone ?: "") }
    var address by rememberSaveable { mutableStateOf(initial?.address ?: "") }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    // false: chưa bấm Save, chưa hiện lỗi; true: hiện lỗi của các ô chưa hợp lệ
    var submitted by rememberSaveable { mutableStateOf(false) }

    // Kiểm tra từng trường, null nghĩa là hợp lệ
    val date = birthDate
    val nameError = if (fullName.isBlank()) "Please enter your full name" else null
    val dateError = when {
        date == null -> "Please select your date of birth"
        date >= System.currentTimeMillis() -> "Date of birth must be in the past"
        else -> null
    }
    val emailError = if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
        "Invalid email"
    } else null
    val phoneError = if (!phone.trim().matches(Regex("0\\d{9}"))) {
        "Phone must have 10 digits and start with 0"
    } else null
    val addressError = if (address.isBlank()) "Please enter your address" else null

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEdit) "Update account" else "Register") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding()                       // bàn phím không che ô nhập
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FormField("Full name", fullName, { fullName = it }, nameError, submitted)

            // Chọn giới tính bằng nút phân đoạn
            Text("Gender")
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                GENDERS.forEachIndexed { index, item ->
                    SegmentedButton(
                        selected = gender == item,
                        onClick = { gender = item },
                        shape = SegmentedButtonDefaults.itemShape(index, GENDERS.size)
                    ) {
                        Text(item)
                    }
                }
            }

            // Chọn ngày sinh bằng hộp thoại
            OutlinedButton(
                onClick = { showDatePicker = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.CalendarMonth, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(
                    date?.let { "Date of birth: ${formatDate(it)}" }
                        ?: "Select date of birth"
                )
            }
            if (submitted && dateError != null) {
                Text(
                    dateError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            FormField(
                "Email", email, { email = it }, emailError, submitted,
                keyboardType = KeyboardType.Email
            )
            FormField(
                "Phone number", phone, { phone = it }, phoneError, submitted,
                keyboardType = KeyboardType.Phone
            )
            FormField(
                "Address", address, { address = it }, addressError, submitted,
                singleLine = false
            )

            Button(
                onClick = {
                    submitted = true
                    val valid = listOf(
                        nameError, dateError, emailError, phoneError, addressError
                    ).all { it == null }
                    if (valid && date != null) {
                        onSave(
                            Account(
                                fullName = fullName.trim(),
                                gender = gender,
                                birthDate = date,
                                email = email.trim(),
                                phone = phone.trim(),
                                address = address.trim()
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }

    if (showDatePicker) {
        BirthDateDialog(
            initial = birthDate,
            onDismiss = { showDatePicker = false },
            onSelect = {
                birthDate = it
                showDatePicker = false
            }
        )
    }
}

// Ô nhập kèm dòng báo lỗi, dùng chung cho cả 4 ô văn bản
// error: nội dung lỗi (null: hợp lệ); showError: có hiện lỗi hay chưa
@Composable
private fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    showError: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = showError && error != null,
        supportingText = { if (showError && error != null) Text(error) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = singleLine,
        maxLines = if (singleLine) 1 else 3,
        modifier = Modifier.fillMaxWidth()
    )
}

// Hộp thoại chọn ngày sinh bằng DatePicker của Material 3
@Composable
private fun BirthDateDialog(
    initial: Long?,
    onDismiss: () -> Unit,
    onSelect: (Long) -> Unit
) {
    val thisYear = Calendar.getInstance().get(Calendar.YEAR)
    val state = rememberDatePickerState(
        // Mặc định là 01/01/2000 (mili giây theo giờ UTC)
        initialSelectedDateMillis = initial ?: 946_684_800_000L,
        yearRange = 1920..thisYear
    )
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                // selectedDateMillis là null khi chưa chọn ngày nào
                onClick = { state.selectedDateMillis?.let(onSelect) },
                enabled = state.selectedDateMillis != null
            ) {
                Text("Done")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    ) {
        DatePicker(state = state)
    }
}
