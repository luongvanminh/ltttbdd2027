package com.minhlv.thuchanhbuoi6.page.product

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi6.conf.TitleStyle

@Composable
fun ProductList(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Product List page", style = TitleStyle)
    }
}
