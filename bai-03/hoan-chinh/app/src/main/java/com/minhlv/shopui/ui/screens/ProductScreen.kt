package com.minhlv.shopui.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.data.sampleProducts
import com.minhlv.shopui.ui.components.CategoryChips
import com.minhlv.shopui.ui.components.ProductGalleryView
import com.minhlv.shopui.ui.components.ProductGridView
import com.minhlv.shopui.ui.components.ProductListView
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(onProduct: (Product) -> Unit, columns: GridCells) {
    var selected by remember { mutableStateOf(setOf<String>()) }
    var showFilter by remember { mutableStateOf(false) }
    val products = remember(selected) {
        sampleProducts.filter { selected.isEmpty() || it.category in selected }
    }
    val tabs = listOf("List", "Grid", "Gallery")
    val pagerState = rememberPagerState { tabs.size }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Products") },
                actions = {
                    IconButton(onClick = { showFilter = true }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            PrimaryTabRow(selectedTabIndex = pagerState.currentPage) {
                tabs.forEachIndexed { i, title ->
                    Tab(
                        selected = pagerState.currentPage == i,
                        onClick = { scope.launch { pagerState.animateScrollToPage(i) } },
                        text = { Text(title) }
                    )
                }
            }
            HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
                when (page) {
                    0 -> ProductListView(products, onProduct)
                    1 -> ProductGridView(products, columns, onProduct)
                    else -> ProductGalleryView(products)
                }
            }
        }
    }

    if (showFilter) {
        ModalBottomSheet(onDismissRequest = { showFilter = false }) {
            Column(
                modifier = Modifier.padding(16.dp).navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Filter by category", style = MaterialTheme.typography.titleMedium)
                CategoryChips(
                    selected = selected,
                    onToggle = { c -> selected = if (c in selected) selected - c else selected + c }
                )
                Button(
                    onClick = { showFilter = false },
                    modifier = Modifier.align(Alignment.End)
                ) { Text("Apply") }
            }
        }
    }
}
