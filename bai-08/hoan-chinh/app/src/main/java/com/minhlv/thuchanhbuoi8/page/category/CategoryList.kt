package com.minhlv.thuchanhbuoi8.page.category

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.minhlv.thuchanhbuoi8.R
import com.minhlv.thuchanhbuoi8.data.model.CategoryModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryList(
    modifier: Modifier = Modifier,
    onAdd: () -> Unit,
    onEdit: (CategoryModel) -> Unit
) {
    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = { TopAppBar(title = { Text("Category List") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) {
                Icon(painterResource(R.drawable.ic_add), contentDescription = "Add New")
            }
        }
    ) { innerPadding ->
        CategoryBuilder(onEdit = onEdit, modifier = Modifier.padding(innerPadding))
    }
}
