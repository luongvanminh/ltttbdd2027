package com.minhlv.myshop.page.lab2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.ui.theme.MyShopTheme

@Composable
private fun GalleryRow(
    title: String,
    whenToUse: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit        // trailing lambda: thành phần mẫu nằm bên phải
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                whenToUse,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        content()
    }
}

@Composable
fun ButtonGallery(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        GalleryRow("Button", "Hành động chính: Lưu, Đăng nhập") {
            Button(onClick = {}) { Text("Filled") }
        }
        GalleryRow("FilledTonalButton", "Cạnh nút chính: Thêm vào giỏ") {
            FilledTonalButton(onClick = {}) { Text("Tonal") }
        }
        GalleryRow("ElevatedButton", "Nền nhiều chi tiết (có đổ bóng)") {
            ElevatedButton(onClick = {}) { Text("Elevated") }
        }
        GalleryRow("OutlinedButton", "Hành động phụ: Hủy, Chi tiết") {
            OutlinedButton(onClick = {}) { Text("Outlined") }
        }
        GalleryRow("TextButton", "Trong hộp thoại, trong thẻ") {
            TextButton(onClick = {}) { Text("Text") }
        }
        GalleryRow("IconButton", "Chỉ có biểu tượng: Chia sẻ") {
            IconButton(onClick = {}) { Icon(Icons.Default.Share, contentDescription = "Chia sẻ") }
        }
        GalleryRow("FloatingActionButton", "Hành động chính duy nhất của màn hình") {
            FloatingActionButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = "Thêm") }
        }
        GalleryRow("AssistChip", "Hành động nhanh theo ngữ cảnh") {
            AssistChip(
                onClick = {},
                label = { Text("Chỉ đường") },
                leadingIcon = { Icon(Icons.Default.Place, contentDescription = null) }
            )
        }
        GalleryRow("Button (enabled = false)", "Chưa đủ điều kiện thao tác") {
            Button(onClick = {}, enabled = false) { Text("Vô hiệu") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ButtonGalleryPreview() {
    MyShopTheme { Surface { ButtonGallery(Modifier.padding(16.dp)) } }
}
