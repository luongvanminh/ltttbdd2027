package com.minhlv.myshop.page.lab2

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import kotlinx.coroutines.delay

@Composable
fun FakeLoading(modifier: Modifier = Modifier) {
    var running by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }

    // LaunchedEffect chạy coroutine khi running đổi giá trị
    LaunchedEffect(running) {
        if (running) {
            progress = 0f
            delay(1500)                       // giai đoạn chờ: chưa biết tiến độ
            for (i in 1..10) {
                delay(300)
                progress = i / 10f            // giai đoạn có tiến độ
            }
            running = false
        }
    }
    val animated by animateFloatAsState(targetValue = progress, label = "progress")

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { running = true }, enabled = !running) { Text("Tải dữ liệu") }
        if (running && progress == 0f) {
            CircularProgressIndicator()       // không biết thời gian: indeterminate
        }
        if (progress > 0f) {
            LinearProgressIndicator(
                progress = { animated },      // biết tiến độ: determinate, 0f..1f
                modifier = Modifier.fillMaxWidth()
            )
            Text("${(animated * 100).roundToInt()}%")
        }
    }
}
