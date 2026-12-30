package com.minhlv.myshop.page.common

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.minhlv.myshop.R

@Composable
fun ProductImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.place_holder_product),
        contentDescription = "Ảnh sản phẩm",   // mô tả cho TalkBack; null chỉ dùng cho ảnh trang trí
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}
