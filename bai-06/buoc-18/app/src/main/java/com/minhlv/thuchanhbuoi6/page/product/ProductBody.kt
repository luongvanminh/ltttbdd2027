package com.minhlv.thuchanhbuoi6.page.product

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi6.R
import com.minhlv.thuchanhbuoi6.conf.URL_PRODUCT_IMG
import com.minhlv.thuchanhbuoi6.conf.formatPrice
import com.minhlv.thuchanhbuoi6.data.model.ProductModel
import com.minhlv.thuchanhbuoi6.data.model.ProductViewModel
import com.minhlv.thuchanhbuoi6.page.AssetImage

@Composable
fun ItemProductView(
    product: ProductModel,
    productViewModel: ProductViewModel = viewModel()
) {
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = Modifier
            .padding(4.dp)
            .aspectRatio(0.75f)
            .background(Color.White, shape)
            .border(1.5.dp, Color(0xFF03A9F4), shape),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AssetImage(
            path = URL_PRODUCT_IMG + product.img.orEmpty(),
            contentDescription = product.name,
            modifier = Modifier
                .padding(top = 8.dp)
                .fillMaxWidth()
                .height(100.dp),
            contentScale = ContentScale.Fit
        )
        Text(
            text = product.name.orEmpty(),
            fontSize = 15.sp,
            lineHeight = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = formatPrice(product.price ?: 0),
            fontSize = 15.sp,
            lineHeight = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )
        ElevatedButton(
            onClick = { productViewModel.addToCart(product) },
            shape = RoundedCornerShape(20.dp)
        ) {
            Icon(
                painterResource(R.drawable.ic_add),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Add")
        }
    }
}
