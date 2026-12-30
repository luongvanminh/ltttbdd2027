package com.minhlv.productapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun ProductDialog(
    initial: Product?,   // null là thêm mới, có giá trị là sửa
    onDismiss: () -> Unit,
    onSave: (ProductBody) -> Unit
) {
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var price by remember { mutableStateOf(initial?.price?.toString() ?: "") }
    var desc by remember { mutableStateOf(initial?.description ?: "") }
    val priceValue = price.toDoubleOrNull()
    val valid = name.isNotBlank() && priceValue != null && priceValue >= 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Thêm sản phẩm" else "Sửa sản phẩm") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(name, { name = it }, label = { Text("Tên") }, singleLine = true)
                OutlinedTextField(
                    price, { price = it }, label = { Text("Giá") }, singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                OutlinedTextField(desc, { desc = it }, label = { Text("Mô tả") })
            }
        },
        confirmButton = {
            TextButton(enabled = valid, onClick = {
                onSave(
                    ProductBody(
                        name = name.trim(),
                        price = priceValue!!,
                        description = desc.trim(),
                        image = initial?.image
                            ?: "https://ltttbdd2027.luongvanminh2024.workers.dev/hinh/nike_0${(1..9).random()}.jpg"
                    )
                )
            }) { Text("Lưu") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Hủy") } }
    )
}
