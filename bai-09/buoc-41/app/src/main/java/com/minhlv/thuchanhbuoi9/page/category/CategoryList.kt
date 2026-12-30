@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.category

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi9.page.common.CategoryRow
import com.minhlv.thuchanhbuoi9.page.common.LoadingBox
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Người dùng chỉ xem danh sách danh mục
@Composable
fun CategoryList(categoryViewModel: CategoryViewModel = viewModel()) {
    val categories by categoryViewModel.categories.collectAsStateWithLifecycle()
    val list = categories

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Category List") },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        if (list == null) {
            LoadingBox(Modifier.padding(innerPadding))
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(list, key = { it.id ?: 0 }) { category ->
                    CategoryRow(category)
                }
            }
        }
    }
}
