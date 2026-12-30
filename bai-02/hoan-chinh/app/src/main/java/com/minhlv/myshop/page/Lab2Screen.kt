package com.minhlv.myshop.page

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.minhlv.myshop.data.sample.sampleCategories
import com.minhlv.myshop.data.sample.sampleProducts
import com.minhlv.myshop.page.common.CategoryChips
import com.minhlv.myshop.page.common.ProductCard
import com.minhlv.myshop.page.common.SectionCard
import com.minhlv.myshop.page.lab2.ButtonGallery
import com.minhlv.myshop.page.lab2.DeleteFlowDemo
import com.minhlv.myshop.page.lab2.FakeLoading
import com.minhlv.myshop.page.lab2.LayoutDemo
import com.minhlv.myshop.page.lab2.ModifierDemo
import com.minhlv.myshop.page.lab2.StyleDemo
import com.minhlv.myshop.page.lab2.TypographyDemo
import com.minhlv.myshop.ui.theme.MyShopTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Lab2Screen(
    dynamicColor: Boolean,
    onDynamicColorChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var cartCount by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("My Shop") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)               // quên dòng này: nội dung bị thanh trên che
                .verticalScroll(rememberScrollState())   // cuộn tạm; danh sách dài sẽ dùng LazyColumn (Bài 4)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HomeHeader(
                userName = "Minh",
                cartCount = cartCount,
                onCartClick = {
                    scope.launch { snackbarHostState.showSnackbar("Giỏ hàng có $cartCount sản phẩm") }
                }
            )
            SectionCard("Danh mục") { CategoryChips(sampleCategories) }
            SectionCard("Sản phẩm: Card, Image, Badge, nút") {
                sampleProducts.forEach { p ->
                    ProductCard(
                        product = p,
                        onAddToCart = { cartCount++ },
                        onDetail = {
                            scope.launch { snackbarHostState.showSnackbar("Chi tiết ${p.name}: làm ở bài sau") }
                        }
                    )
                }
            }
            SectionCard("Modifier") { ModifierDemo() }
            SectionCard("Row, Column, Box, weight") { LayoutDemo() }
            SectionCard("Kiểu chữ của theme") { TypographyDemo() }
            SectionCard("Nút bấm") { ButtonGallery() }
            SectionCard("Thanh tiến trình") { FakeLoading() }
            SectionCard("AlertDialog và Snackbar") { DeleteFlowDemo(snackbarHostState) }
            SectionCard("Theme và tùy biến") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Dynamic color (Android 12+)")
                    Switch(checked = dynamicColor, onCheckedChange = onDynamicColorChange)
                }
                StyleDemo()
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 1800, name = "Sáng")
@Preview(showBackground = true, heightDp = 1800, uiMode = UI_MODE_NIGHT_YES, name = "Tối")
@Composable
private fun Lab2ScreenPreview() {
    MyShopTheme { Lab2Screen(dynamicColor = false, onDynamicColorChange = {}) }
}
