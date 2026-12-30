package com.minhlv.shopui.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.minhlv.shopui.ui.screens.CategoryScreen
import com.minhlv.shopui.ui.screens.HomeScreen
import com.minhlv.shopui.ui.screens.ProductScreen
import com.minhlv.shopui.ui.screens.UserScreen

enum class Dest(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Default.Home),
    Category("Category", Icons.Default.Category),
    Products("Products", Icons.Default.ShoppingBag),
    User("User", Icons.Default.Person)
}

@Composable
fun AppRoot() {
    var current by rememberSaveable { mutableStateOf(Dest.Home) }
    MainScaffold(current = current, onSelect = { current = it })
}

@Composable
private fun MainScaffold(
    current: Dest,
    onSelect: (Dest) -> Unit
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                Dest.entries.forEach { d ->
                    NavigationBarItem(
                        selected = d == current,
                        onClick = { onSelect(d) },
                        icon = { Icon(d.icon, contentDescription = null) },
                        label = { Text(d.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)) {
            CurrentScreen(current)
        }
    }
}

@Composable
private fun CurrentScreen(current: Dest) {
    when (current) {
        Dest.Home -> HomeScreen()
        Dest.Category -> CategoryScreen(onProduct = {})
        Dest.Products -> ProductScreen(onProduct = {})
        Dest.User -> UserScreen()
    }
}
