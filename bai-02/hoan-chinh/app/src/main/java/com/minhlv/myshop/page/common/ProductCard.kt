package com.minhlv.myshop.page.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.data.sample.SampleProduct
import com.minhlv.myshop.data.sample.sampleProducts
import com.minhlv.myshop.ui.theme.MyShopTheme

@Composable
fun ProductCard(
    product: SampleProduct,
    onAddToCart: () -> Unit,      // MỚI
    onDetail: () -> Unit,         // MỚI
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        // Box: ảnh ở dưới, nhãn MỚI nằm chồng lên góc trên trái
        Box {
            ProductImage(Modifier.fillMaxWidth().height(160.dp))
            if (product.isNew) {
                Text(
                    text = "MỚI",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onTertiary,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .background(MaterialTheme.colorScheme.tertiary, RoundedCornerShape(50))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            // AnnotatedString: nhiều kiểu chữ trong cùng một Text
            Text(
                text = buildAnnotatedString {
                    append("Giá: ")
                    withStyle(
                        SpanStyle(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    ) { append(product.price.toVnd()) }
                }
            )
            Text(
                text = if (product.stock > 0) "Còn ${product.stock} sản phẩm" else "Hết hàng",
                style = MaterialTheme.typography.bodySmall,
                color = if (product.stock > 0) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.error
            )
        }
        HorizontalDivider()
        // MỚI: hai nút chia đều chiều rộng bằng weight(1f)
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(onClick = onDetail, modifier = Modifier.weight(1f)) {
                Text("Chi tiết")
            }
            FilledTonalButton(
                onClick = onAddToCart,
                modifier = Modifier.weight(1f),
                enabled = product.stock > 0      // hết hàng thì vô hiệu
            ) { Text("Thêm vào giỏ") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductCardPreview() {
    MyShopTheme {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                sampleProducts.forEach { ProductCard(it, onAddToCart = {}, onDetail = {}) }
            }
        }
    }
}
