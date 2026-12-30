package com.minhlv.myshop.page.lab2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun TypographyDemo(modifier: Modifier = Modifier) {
    val t = MaterialTheme.typography
    val styles = listOf(
        "headlineMedium" to t.headlineMedium,
        "titleLarge" to t.titleLarge,
        "titleMedium" to t.titleMedium,
        "bodyLarge" to t.bodyLarge,
        "bodyMedium" to t.bodyMedium,
        "labelMedium" to t.labelMedium
    )
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        styles.forEach { (name, style) -> Text(text = "$name: My Shop", style = style) }
        Text(
            text = "Đoạn văn bản rất dài dùng để thử thuộc tính maxLines và overflow của Text",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
