package com.minhlv.thuchanhbuoi4.page.category

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi4.conf.URL_IMG
import com.minhlv.thuchanhbuoi4.data.model.Category
import com.minhlv.thuchanhbuoi4.page.AssetImage

@Composable
fun ItemCategoryView(category: Category) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)          // tương đương margin
            .background(Color(0xFF8BABE7))
            .padding(16.dp)                    // padding bên trong nền
    ) {
        AssetImage(
            path = URL_IMG + category.img.orEmpty(),
            contentDescription = category.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(15.dp))
        )
    }
}
