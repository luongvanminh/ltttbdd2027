@file:OptIn(ExperimentalMaterial3Api::class)

package com.minhlv.thuchanhbuoi5.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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
    var email by rememberSaveable { mutableStateOf(initial?.email ?: "") }
    var phone by rememberSaveable { mutableStateOf(initial?.phone ?: "") }
    var address by rememberSaveable { mutableStateOf(initial?.address ?: "") }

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
            FormField("Full name", fullName, { fullName = it })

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

            FormField(
                "Email", email, { email = it },
                keyboardType = KeyboardType.Email
            )
            FormField(
                "Phone number", phone, { phone = it },
                keyboardType = KeyboardType.Phone
            )
            FormField(
                "Address", address, { address = it },
                singleLine = false
            )
        }
    }
}

// Ô nhập dùng chung cho cả 4 ô văn bản
@Composable
private fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = singleLine,
        maxLines = if (singleLine) 1 else 3,
        modifier = Modifier.fillMaxWidth()
    )
}
