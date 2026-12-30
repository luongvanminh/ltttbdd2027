package com.minhlv.shopui.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun Staircase(
    modifier: Modifier = Modifier,
    step: Dp = 24.dp,
    content: @Composable () -> Unit
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val placeables = measurables.map { it.measure(loose) }
        val stepPx = step.roundToPx()
        val width = ((placeables.maxOfOrNull { it.width } ?: 0) +
            stepPx * (placeables.size - 1).coerceAtLeast(0))
            .coerceIn(constraints.minWidth, constraints.maxWidth)
        val height = placeables.sumOf { it.height }
            .coerceIn(constraints.minHeight, constraints.maxHeight)

        layout(width, height) {
            var y = 0
            placeables.forEachIndexed { i, placeable ->
                placeable.place(x = i * stepPx, y = y)
                y += placeable.height
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StaircasePreview() {
    MaterialTheme {
        Staircase(Modifier.padding(16.dp)) {
            repeat(3) {
                Surface(
                    modifier = Modifier.size(width = 160.dp, height = 56.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) { Text("Promo ${it + 1}") }
                }
            }
        }
    }
}
