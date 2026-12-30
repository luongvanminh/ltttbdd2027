package com.minhlv.thuchanhbuoi5.page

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minhlv.thuchanhbuoi5.conf.TitleStyle
import com.minhlv.thuchanhbuoi5.conf.URL_LOGO
import com.minhlv.thuchanhbuoi5.data.model.Category
import com.minhlv.thuchanhbuoi5.data.model.sampleCategories

@Composable
fun CategoryScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Category list", style = TitleStyle)
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(sampleCategories) { category ->
                ItemCategoryView(category)
            }
        }
    }
}

// Một dòng danh mục: logo (từ assets) và tên, trên nền xanh
@Composable
private fun ItemCategoryView(category: Category) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(Color(0xFF8BABE7))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AssetImage(
            path = URL_LOGO + category.logo,
            contentDescription = category.name,
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(15.dp))
        )
        Spacer(Modifier.width(16.dp))
        Text(
            text = category.name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
