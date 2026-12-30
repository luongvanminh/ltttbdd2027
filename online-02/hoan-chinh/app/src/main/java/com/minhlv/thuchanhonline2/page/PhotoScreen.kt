package com.minhlv.thuchanhonline2.page

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.minhlv.thuchanhonline2.R
import com.minhlv.thuchanhonline2.component.DetailSheet
import com.minhlv.thuchanhonline2.component.ZoomImage
import com.minhlv.thuchanhonline2.model.sampleProducts

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoScreen(productId: Int, onBack: () -> Unit) {
    // Lấy từ danh sách gốc, nên sản phẩm bị xóa khỏi danh sách vẫn xem được
    val product = sampleProducts.first { it.id == productId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(product.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            ZoomImage(image = product.image, description = product.name)
            DetailSheet(product = product)
        }
    }
}
