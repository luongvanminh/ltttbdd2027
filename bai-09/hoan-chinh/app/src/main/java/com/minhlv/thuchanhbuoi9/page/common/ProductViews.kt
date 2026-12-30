@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import io.github.robinpcrd.cupertino.CupertinoSegmentedControl
import io.github.robinpcrd.cupertino.CupertinoSegmentedControlTab
import io.github.robinpcrd.cupertino.CupertinoSurface
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Nút chuyển List / Grid và hiệu ứng khi đổi dạng hiển thị
@Composable
fun ProductSwitcher(
    products: List<ProductModel>?,
    modifier: Modifier = Modifier,
    list: @Composable (List<ProductModel>) -> Unit,
    grid: @Composable (List<ProductModel>) -> Unit
) {
    var isGrid by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Chọn dạng hiển thị bằng nút phân đoạn kiểu iOS
        CupertinoSegmentedControl(
            selectedTabIndex = if (isGrid) 1 else 0,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            CupertinoSegmentedControlTab(onClick = { isGrid = false }, isSelected = !isGrid) {
                CupertinoText("List")
            }
            CupertinoSegmentedControlTab(onClick = { isGrid = true }, isSelected = isGrid) {
                CupertinoText("Grid")
            }
        }

        AnimatedContent(
            targetState = isGrid,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            transitionSpec = {
                (fadeIn(tween(300)) + scaleIn(initialScale = 0.9f)) togetherWith fadeOut(tween(200))
            },
            label = "listGrid"
        ) { showGrid ->
            when {
                products == null -> LoadingBox()
                showGrid -> grid(products)
                else -> list(products)
            }
        }
    }
}

// Một dòng sản phẩm; trailing là phần nút ở cuối dòng (có thể để trống)
@Composable
fun ProductRow(
    product: ProductModel,
    onClick: () -> Unit,
    trailing: @Composable () -> Unit = {}
) {
    CupertinoSurface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductImage(
                url = product.img,
                modifier = Modifier.size(40.dp).clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                CupertinoText(product.name, style = CupertinoTheme.typography.headline)
                CupertinoText(
                    "\$${product.price} · Stock: ${product.stock}",
                    color = CupertinoTheme.colorScheme.secondaryLabel
                )
            }
            trailing()
        }
    }
}

// Dạng lưới; actions là các nút ở cuối mỗi ô
@Composable
fun ProductGrid(
    products: List<ProductModel>,
    onClick: (ProductModel) -> Unit,
    actions: @Composable RowScope.(ProductModel) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(products) { product ->
            CupertinoSurface(
                onClick = { onClick(product) },
                modifier = Modifier.aspectRatio(3f / 4f),
                shape = CupertinoTheme.shapes.medium,
                color = CupertinoTheme.colorScheme.secondarySystemGroupedBackground
            ) {
                Column {
                    ProductImage(
                        url = product.img,
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        contentScale = ContentScale.Crop
                    )
                    CupertinoText(
                        text = product.name,
                        modifier = Modifier.padding(start = 8.dp, top = 8.dp, end = 8.dp),
                        style = CupertinoTheme.typography.headline,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    CupertinoText(
                        text = "\$${product.price} · Stock: ${product.stock}",
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        actions(product)
                    }
                }
            }
        }
    }
}
