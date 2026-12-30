package com.minhlv.thuchanhonline2.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

// Bản tạm, Bước 12 sẽ thay bằng màn hình xem ảnh
@Composable
fun PhotoScreen(productId: Int, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ảnh sản phẩm số $productId")
        Button(onClick = onBack) { Text("Quay lại") }
    }
}
