package com.minhlv.myshop.page.lab2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.ui.theme.MyShopTheme

@Composable
private fun DemoBox(label: String) = Box(
    modifier = Modifier
        .size(40.dp)
        .background(MaterialTheme.colorScheme.secondaryContainer),
    contentAlignment = Alignment.Center
) { Text(label) }

@Composable
fun LayoutDemo(modifier: Modifier = Modifier) {
    val options = listOf<Pair<String, Arrangement.Horizontal>>(
        "Start" to Arrangement.Start,
        "Center" to Arrangement.Center,
        "End" to Arrangement.End,
        "SpaceBetween" to Arrangement.SpaceBetween,
        "SpaceAround" to Arrangement.SpaceAround,
        "SpaceEvenly" to Arrangement.SpaceEvenly
    )
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { (name, arrangement) ->
            Text(name, style = MaterialTheme.typography.labelMedium)
            // Phải có fillMaxWidth() thì Arrangement mới có chỗ trống để phân phối
            Row(Modifier.fillMaxWidth(), horizontalArrangement = arrangement) {
                DemoBox("1"); DemoBox("2"); DemoBox("3")
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("weight 1 : 2", style = MaterialTheme.typography.labelMedium)
        Row(Modifier.fillMaxWidth()) {
            Box(Modifier.weight(1f).height(32.dp).background(MaterialTheme.colorScheme.primary))
            Box(Modifier.weight(2f).height(32.dp).background(MaterialTheme.colorScheme.tertiary))
        }
        Text("fillMaxWidth(0.5f): chiếm một nửa chiều rộng cha, không xét các phần tử anh em",
            style = MaterialTheme.typography.bodySmall)
        Box(Modifier.fillMaxWidth(0.5f).height(32.dp).background(MaterialTheme.colorScheme.error))
    }
}

@Preview(showBackground = true)
@Composable
private fun LayoutDemoPreview() {
    MyShopTheme { Surface { LayoutDemo(Modifier.padding(16.dp)) } }
}
