@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.admin.page.category

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.admin.viewmodel.AdminCategoryViewModel
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Xmark
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionTextField
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

@Composable
fun AdminCategoryAdd(
    category: CategoryModel?,          // null: thêm mới
    onClose: () -> Unit,
    adminViewModel: AdminCategoryViewModel = viewModel()
) {
    var name by rememberSaveable { mutableStateOf(category?.name.orEmpty()) }
    var desc by rememberSaveable { mutableStateOf(category?.desc.orEmpty()) }
    val title = if (category == null) "Add New Category" else "Update Category"

    CupertinoScaffold(
        containerColor = CupertinoTheme.colorScheme.systemGroupedBackground,
        topBar = {
            CupertinoTopAppBar(
                title = { CupertinoText(title) },
                navigationIcon = {
                    CupertinoIconButton(onClick = onClose) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.Xmark,
                            contentDescription = "Close"
                        )
                    }
                },
                isTranslucent = false
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
        ) {
            // CupertinoSection: nhóm ô nhập kiểu iOS
            CupertinoSection(title = { CupertinoText("Name") }) {
                SectionTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { CupertinoText("Enter name") },
                    singleLine = true
                )
            }
            CupertinoSection(title = { CupertinoText("Description") }) {
                SectionTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    placeholder = { CupertinoText("Enter description") },
                    minLines = 7,
                    maxLines = 7
                )
            }
            CupertinoButton(
                onClick = {
                    adminViewModel.save(CategoryModel(category?.id, name, desc))
                    onClose()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                CupertinoText("Save")
            }
        }
    }
}
