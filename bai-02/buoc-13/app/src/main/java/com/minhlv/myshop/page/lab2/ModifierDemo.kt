package com.minhlv.myshop.page.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.ui.theme.MyShopTheme

@Composable
fun ModifierDemo(modifier: Modifier = Modifier) {
    val color = MaterialTheme.colorScheme.primaryContainer
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            // A: nền trước, đệm sau -> vùng màu to ra (đệm nằm TRONG vùng màu)
            Text("A", Modifier.background(color).padding(16.dp))
            // B: đệm trước, nền sau -> lề ngoài (đệm nằm NGOÀI vùng màu)
            Text("B", Modifier.padding(16.dp).background(color))
        }
        // Chuỗi modifier: kích thước, cắt tròn, nền, viền, bấm
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .border(2.dp, MaterialTheme.colorScheme.secondary, CircleShape)
                .clickable { }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ModifierDemoPreview() {
    MyShopTheme { Surface { ModifierDemo(Modifier.padding(16.dp)) } }
}
