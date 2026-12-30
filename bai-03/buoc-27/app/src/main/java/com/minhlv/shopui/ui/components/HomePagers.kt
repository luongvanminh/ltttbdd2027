package com.minhlv.shopui.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.sampleProducts

@Composable
fun FeaturedCarousel(onClick: (Product) -> Unit, modifier: Modifier = Modifier) {
    val items = remember { sampleProducts.take(8) }
    HorizontalMultiBrowseCarousel(
        state = rememberCarouselState { items.size },
        modifier = modifier.fillMaxWidth().height(200.dp),
        preferredItemWidth = 180.dp,
        itemSpacing = 8.dp,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) { i ->
        ProductImage(
            items[i],
            Modifier
                .fillMaxSize()
                .maskClip(MaterialTheme.shapes.extraLarge)
                .clickable { onClick(items[i]) }
        )
    }
}

@Composable
fun TipsPager(modifier: Modifier = Modifier) {
    val tips = listOf(
        "Free shipping over $50",
        "New arrivals every Monday",
        "Rate products to earn points"
    )
    VerticalPager(
        state = rememberPagerState { tips.size },
        modifier = modifier.fillMaxWidth().height(64.dp).padding(horizontal = 16.dp)
    ) { i ->
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.tertiaryContainer
        ) {
            Box(Modifier.padding(16.dp), contentAlignment = Alignment.CenterStart) {
                Text(tips[i])
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomePagersPreview() {
    MaterialTheme {
        Column {
            FeaturedCarousel(onClick = {})
            TipsPager()
        }
    }
}
