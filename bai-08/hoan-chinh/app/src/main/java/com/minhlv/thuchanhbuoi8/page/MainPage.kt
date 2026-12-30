package com.minhlv.thuchanhbuoi8.page

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.minhlv.thuchanhbuoi8.R
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel
import com.minhlv.thuchanhbuoi8.data.model.ProductModel
import com.minhlv.thuchanhbuoi8.page.category.CategoryList
import com.minhlv.thuchanhbuoi8.page.product.ProductList

private data class NavItem(val label: String, @DrawableRes val icon: Int)

private val navItems = listOf(
    NavItem("Home", R.drawable.ic_home),
    NavItem("Category", R.drawable.ic_category),
    NavItem("Product", R.drawable.ic_list)
)

private val SelectedColor = Color(0xFF0B07E9)

@Composable
fun MainPage(
    onAddCategory: () -> Unit,
    onEditCategory: (CategoryModel) -> Unit,
    onAddProduct: () -> Unit,
    onEditProduct: (ProductModel) -> Unit,
    onProductDetail: (ProductModel) -> Unit
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        // Mỗi màn hình con tự có thanh tiêu đề riêng
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            NavigationBar {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(painterResource(item.icon), contentDescription = null) },
                        label = { Text(item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SelectedColor,
                            selectedTextColor = SelectedColor
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (selectedIndex) {
            0 -> HomeScreen(contentModifier)
            1 -> CategoryList(contentModifier, onAddCategory, onEditCategory)
            else -> ProductList(contentModifier, onAddProduct, onEditProduct, onProductDetail)
        }
    }
}
