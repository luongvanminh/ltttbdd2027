package com.minhlv.myshop.page.lab2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.page.common.PrimaryButton

@Composable
fun StyleDemo(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // 1. Tùy biến một nút: tham số + ButtonDefaults, màu vẫn lấy từ theme
        Button(
            onClick = {},
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onTertiary
            ),
            contentPadding = PaddingValues(horizontal = 24.dp)
        ) { Text("Thanh toán") }

        // 2. Ghi đè theme cục bộ: copy() đổi một giá trị, giữ nguyên các giá trị còn lại
        MaterialTheme(
            shapes = MaterialTheme.shapes.copy(medium = RoundedCornerShape(0.dp))
        ) {
            Card { Text("Góc vuông chỉ trong vùng này", Modifier.padding(16.dp)) }
        }

        // 3. Wrapper tạo ở Bước 20
        PrimaryButton(text = "Mua ngay", onClick = {})
    }
}
