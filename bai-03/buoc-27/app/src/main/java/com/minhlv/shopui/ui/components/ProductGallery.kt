package com.minhlv.shopui.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.sampleProducts

@Composable
fun ProductGallery(p: Product, modifier: Modifier = Modifier) {
    val state = rememberPagerState { 3 }
    Box(modifier) {
        HorizontalPager(
            state = state,
            modifier = Modifier.fillMaxSize(),
            pageSpacing = 8.dp
        ) { i ->
            ProductImage(
                p.copy(color = p.color.copy(alpha = 1f - i * 0.25f)),
                Modifier.fillMaxSize(),
                showBadge = false
            )
        }
        Row(
            modifier = Modifier.align(Alignment.BottomCenter).padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(3) { i ->
                val alpha = if (state.currentPage == i) 1f else 0.5f
                Box(
                    Modifier
                        .size(8.dp)
                        .background(Color.White.copy(alpha = alpha), CircleShape)
                )
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 240)
@Composable
private fun ProductGalleryPreview() {
    MaterialTheme { ProductGallery(sampleProducts[2], Modifier.fillMaxSize()) }
}
