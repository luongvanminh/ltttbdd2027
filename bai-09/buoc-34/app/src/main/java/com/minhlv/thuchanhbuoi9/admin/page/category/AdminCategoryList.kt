@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.admin.page.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.admin.viewmodel.AdminCategoryViewModel
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi9.page.common.CategoryRow
import com.minhlv.thuchanhbuoi9.page.common.LoadingBox
import com.minhlv.thuchanhbuoi9.page.common.SwipeRevealItem
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Plus
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun AdminCategoryList(
    onAdd: () -> Unit,
    onEdit: (CategoryModel) -> Unit,
    categoryViewModel: CategoryViewModel = viewModel(),
    adminViewModel: AdminCategoryViewModel = viewModel()
) {
    val categories by categoryViewModel.categories.collectAsStateWithLifecycle()
    val list = categories
    // id của dòng đang mở nút Sửa, Xóa (null: không có dòng nào mở)
    var openId by remember { mutableStateOf<Int?>(null) }

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText("Manage Categories") },
                // Kiểu iOS: nút thêm nằm trên thanh tiêu đề
                actions = {
                    CupertinoIconButton(onClick = onAdd) {
                        CupertinoIcon(CupertinoIcons.Outlined.Plus, contentDescription = "Add New")
                    }
                },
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
                // key giúp trạng thái vuốt đi đúng theo từng dòng
                items(list, key = { it.id ?: 0 }) { category ->
                    SwipeRevealItem(
                        isOpen = openId == category.id,
                        onOpenChange = { open -> openId = if (open) category.id else null },
                        onEdit = {
                            openId = null
                            onEdit(category)
                        },
                        onDelete = {
                            openId = null
                            category.id?.let { adminViewModel.delete(it) }
                        }
                    ) {
                        // Bấm vào dòng đang mở thì đóng lại
                        CategoryRow(
                            category = category,
                            modifier = Modifier.clickable(enabled = openId != null) { openId = null }
                        )
                    }
                }
            }
        }
    }
}
