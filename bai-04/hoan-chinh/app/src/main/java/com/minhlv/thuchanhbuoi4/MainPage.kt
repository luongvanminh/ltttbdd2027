package com.minhlv.thuchanhbuoi4

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.minhlv.thuchanhbuoi4.conf.MainColor
import com.minhlv.thuchanhbuoi4.page.HomeScreen
import com.minhlv.thuchanhbuoi4.page.category.CategoryScreen
import com.minhlv.thuchanhbuoi4.page.product.ProductScreen

private data class NavItem(val label: String, @DrawableRes val icon: Int)

private val navItems = listOf(
    NavItem("Home", R.drawable.ic_home),
    NavItem("Category", R.drawable.ic_category),
    NavItem("Product", R.drawable.ic_list)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPage() {
    // Thay cho _selectedIndex và setState
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("List Product") })
        },
        bottomBar = {
            NavigationBar {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = {
                            Icon(painterResource(item.icon), contentDescription = null)
                        },
                        label = { Text(item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MainColor,
                            selectedTextColor = MainColor
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        // innerPadding giúp nội dung không bị hai thanh che mất
        val contentModifier = Modifier.padding(innerPadding)
        when (selectedIndex) {
            0 -> HomeScreen(contentModifier)
            1 -> CategoryScreen(contentModifier)
            else -> ProductScreen(contentModifier)
        }
    }
}
