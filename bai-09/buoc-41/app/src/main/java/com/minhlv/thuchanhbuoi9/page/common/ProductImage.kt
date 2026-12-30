@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Photo
import java.io.File

// Ảnh mặc định: app/src/main/assets/images/products/place_holder_product.png
private const val PLACEHOLDER_IMAGE =
    "file:///android_asset/images/products/place_holder_product.png"

// Hiển thị ảnh sản phẩm (dùng chung cho các màn hình)
@Composable
fun ProductImage(
    url: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit
) {
    val model: Any = when {
        url.isBlank() -> PLACEHOLDER_IMAGE     // chưa chọn ảnh
        url.startsWith("/") -> File(url)       // ảnh đã chép vào máy
        else -> url                            // link trên mạng
    }
    AsyncImage(
        model = model,
        contentDescription = null,
        modifier = modifier,
        contentScale = contentScale,
        error = rememberVectorPainter(CupertinoIcons.Outlined.Photo)
    )
}
