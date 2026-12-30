package com.minhlv.shopui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DetailBody(
    gallery: @Composable (Modifier) -> Unit,
    info: @Composable (Modifier) -> Unit
) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        if (maxWidth < 600.dp) {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                gallery(Modifier.fillMaxWidth().height(240.dp))
                info(Modifier.padding(16.dp))
            }
        } else {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                gallery(Modifier.weight(1f).fillMaxHeight())
                info(Modifier.weight(1f).verticalScroll(rememberScrollState()))
            }
        }
    }
}

@Composable
private fun DetailBodyDemo() {
    MaterialTheme {
        DetailBody(
            gallery = { m -> Text("Gallery", m.background(Color.LightGray)) },
            info = { m -> Text("Info", m) }
        )
    }
}

@Preview(widthDp = 400, heightDp = 500, showBackground = true)
@Composable
private fun DetailBodyNarrowPreview() = DetailBodyDemo()

@Preview(widthDp = 840, heightDp = 500, showBackground = true)
@Composable
private fun DetailBodyWidePreview() = DetailBodyDemo()
