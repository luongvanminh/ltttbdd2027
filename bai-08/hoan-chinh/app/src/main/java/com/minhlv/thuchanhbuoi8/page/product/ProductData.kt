package com.minhlv.thuchanhbuoi8.page.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.minhlv.thuchanhbuoi8.R
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.data.viewmodel.ProductViewModel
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
        error = painterResource(R.drawable.ic_broken_image)
    )
}

@Composable
fun ProductBuilder(
    onEdit: (ProductModel) -> Unit,
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel = viewModel()
) {
    val products by productViewModel.products.collectAsStateWithLifecycle()
    val list = products

    if (list == null) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(list) { product ->
                Card {
                    ListItem(
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                        leadingContent = { ProductImage(product.img, Modifier.size(50.dp)) },
                        headlineContent = { Text(product.name) },
                        supportingContent = {
                            Column {
                                if (product.desc.isNotEmpty()) Text(product.desc)
                                Text("Price: \$${product.price}")
                                Text("Category ID: ${product.catId}")
                            }
                        },
                        trailingContent = {
                            Row {
                                IconButton(onClick = {
                                    product.id?.let { productViewModel.delete(it) }
                                }) {
                                    Icon(
                                        painterResource(R.drawable.ic_delete),
                                        contentDescription = "Delete",
                                        tint = Color.Red
                                    )
                                }
                                IconButton(onClick = { onEdit(product) }) {
                                    Icon(
                                        painterResource(R.drawable.ic_edit),
                                        contentDescription = "Edit",
                                        tint = Color(0xFFF9A825)
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}
