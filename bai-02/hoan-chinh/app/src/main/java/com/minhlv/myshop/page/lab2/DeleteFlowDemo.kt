package com.minhlv.myshop.page.lab2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.data.sample.SampleProduct
import com.minhlv.myshop.data.sample.sampleProducts
import com.minhlv.myshop.ui.theme.MyShopTheme
import kotlinx.coroutines.launch

@Composable
fun DeleteFlowDemo(
    snackbarHostState: SnackbarHostState,       // do Scaffold của màn hình sở hữu
    modifier: Modifier = Modifier
) {
    val items = remember { mutableStateListOf(*sampleProducts.toTypedArray()) }
    var pending by remember { mutableStateOf<SampleProduct?>(null) }   // null = không hiện hộp thoại
    val scope = rememberCoroutineScope()

    Column(modifier = modifier) {
        items.forEach { p ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(p.name, Modifier.weight(1f))
                IconButton(onClick = { pending = p }) {
                    Icon(Icons.Default.Delete, contentDescription = "Xóa ${p.name}")
                }
            }
        }
    }

    pending?.let { target ->
        AlertDialog(
            onDismissRequest = { pending = null },
            title = { Text("Xóa sản phẩm?") },
            text = { Text("Bạn muốn xóa ${target.name} khỏi danh sách?") },
            confirmButton = {
                TextButton(onClick = {
                    val index = items.indexOf(target)
                    items.remove(target)
                    pending = null
                    // showSnackbar là hàm suspend: phải gọi trong coroutine
                    scope.launch {
                        val result = snackbarHostState.showSnackbar(
                            message = "Đã xóa ${target.name}",
                            actionLabel = "HOÀN TÁC",
                            duration = SnackbarDuration.Short
                        )
                        if (result == SnackbarResult.ActionPerformed) {
                            items.add(index.coerceAtMost(items.size), target)
                        }
                    }
                }) { Text("Xóa") }
            },
            dismissButton = { TextButton(onClick = { pending = null }) { Text("Hủy") } }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DeleteFlowDemoPreview() {
    val host = remember { SnackbarHostState() }
    MyShopTheme {
        Scaffold(snackbarHost = { SnackbarHost(host) }) { padding ->
            DeleteFlowDemo(host, Modifier.padding(padding).padding(16.dp))
        }
    }
}
