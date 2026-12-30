package com.minhlv.myshop.page

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.ui.theme.MyShopTheme

// Quy tắc composable: @Composable, tên PascalCase, tham số modifier có giá trị mặc định
@Composable
fun HomeScreen(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Home page")
        Text(text = "Xin chào, $name!")
    }
}

@Preview(showBackground = true, name = "Sáng")
@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES, name = "Tối")
@Composable
private fun HomeScreenPreview() {
    MyShopTheme {
        Surface { HomeScreen(name = "Minh") }
    }
}
