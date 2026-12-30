package com.minhlv.thuchanhbuoi6.page.product

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi6.R
import com.minhlv.thuchanhbuoi6.conf.URL_PRODUCT_IMG
import com.minhlv.thuchanhbuoi6.conf.formatPrice
import com.minhlv.thuchanhbuoi6.data.model.ProductModel
import com.minhlv.thuchanhbuoi6.data.model.ProductViewModel
import com.minhlv.thuchanhbuoi6.page.AssetImage

@Composable
fun ProductCart(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Danh sách hàng hóa đã chọn",
            fontSize = 24.sp,
            lineHeight = 30.sp,
            color = Color(0xFFFFC107)
        )
        CartList(modifier = Modifier.weight(1f))
    }
}

// Chỉ phần danh sách đọc state (tương tự Consumer)
@Composable
private fun CartList(
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel = viewModel()
) {
    val cart by productViewModel.cart.collectAsStateWithLifecycle()

    LazyColumn(modifier = modifier.fillMaxWidth()) {
        itemsIndexed(cart) { index, product ->
            ItemCartView(
                product = product,
                onDelete = { productViewModel.removeFromCart(index) }
            )
        }
    }
}

@Composable
private fun ItemCartView(product: ProductModel, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .background(Color(0xFFEEEEEE))
            .padding(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AssetImage(
            path = URL_PRODUCT_IMG + product.img.orEmpty(),
            contentDescription = product.name,
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(Modifier.width(15.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(product.name.orEmpty(), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(formatPrice(product.price ?: 0), fontSize = 15.sp, color = Color.Red)
            Text(
                text = product.desc.orEmpty(),
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = Color.Gray,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
        IconButton(onClick = onDelete) {
            Icon(
                painterResource(R.drawable.ic_delete),
                contentDescription = "Delete",
                tint = Color.Red
            )
        }
    }
}
