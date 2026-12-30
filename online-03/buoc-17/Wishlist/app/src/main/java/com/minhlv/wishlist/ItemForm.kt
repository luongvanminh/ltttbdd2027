package com.minhlv.wishlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemForm(
    initial: Item?,                       // null = thêm mới
    onSave: (name: String, price: Double, note: String) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var price by remember { mutableStateOf(initial?.price?.toLong()?.toString() ?: "") }
    var note by remember { mutableStateOf(initial?.note ?: "") }
    var submitted by remember { mutableStateOf(false) }   // chỉ báo lỗi sau khi bấm Lưu

    val nameError = name.isBlank()
    val priceValue = price.toDoubleOrNull()
    val priceError = priceValue == null || priceValue <= 0

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (initial == null) "Thêm sản phẩm" else "Sửa sản phẩm") })
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Tên") },
                isError = submitted && nameError,
                supportingText = { if (submitted && nameError) Text("Tên không được để trống") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Giá (đ)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = submitted && priceError,
                supportingText = { if (submitted && priceError) Text("Nhập số lớn hơn 0") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Ghi chú (không bắt buộc)") },
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onCancel) { Text("Hủy") }
                Button(onClick = {
                    submitted = true
                    if (!nameError && !priceError) onSave(name.trim(), priceValue!!, note.trim())
                }) { Text("Lưu") }
            }
        }
    }
}
