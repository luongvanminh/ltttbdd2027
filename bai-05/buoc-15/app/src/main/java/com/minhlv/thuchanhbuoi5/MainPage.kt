package com.minhlv.thuchanhbuoi5

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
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
import androidx.compose.ui.graphics.vector.ImageVector
import com.minhlv.thuchanhbuoi5.conf.MainColor
import com.minhlv.thuchanhbuoi5.data.model.Account
import com.minhlv.thuchanhbuoi5.page.AccountScreen
import com.minhlv.thuchanhbuoi5.page.CategoryScreen
import com.minhlv.thuchanhbuoi5.page.HomeScreen

private data class NavItem(val title: String, val icon: ImageVector)

private val navItems = listOf(
    NavItem("Home", Icons.Filled.Home),
    NavItem("Category", Icons.Filled.Category),
    NavItem("Account", Icons.Filled.AccountCircle)
)

// Màn hình chính: thanh điều hướng dưới có 3 mục. Mục đang chọn là một state.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPage(
    account: Account?,
    onRegister: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(navItems[selectedIndex].title) })
        },
        bottomBar = {
            NavigationBar {
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(item.title) },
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
            0 -> HomeScreen(account, onRegister, contentModifier)
            1 -> CategoryScreen(contentModifier)
            else -> AccountScreen(
                account, onRegister, onEdit, onDelete, contentModifier
            )
        }
    }
}
