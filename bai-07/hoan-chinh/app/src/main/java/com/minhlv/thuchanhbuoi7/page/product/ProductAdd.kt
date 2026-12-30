package com.minhlv.thuchanhbuoi7.page.product

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi7.R
import com.minhlv.thuchanhbuoi7.data.helper.ImageStorage
import com.minhlv.thuchanhbuoi7.data.model.CategoryModel
import com.minhlv.thuchanhbuoi7.data.model.ProductModel
import com.minhlv.thuchanhbuoi7.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi7.data.viewmodel.ProductViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductAdd(
    product: ProductModel?,            // null: thêm mới
    onClose: () -> Unit,
    productViewModel: ProductViewModel = viewModel(),
    categoryViewModel: CategoryViewModel = viewModel()
) {
    var name by rememberSaveable { mutableStateOf(product?.name.orEmpty()) }
    var price by rememberSaveable { mutableStateOf(product?.price?.toString().orEmpty()) }
    var img by rememberSaveable { mutableStateOf(product?.img.orEmpty()) }
    var desc by rememberSaveable { mutableStateOf(product?.desc.orEmpty()) }
    var catId by rememberSaveable { mutableStateOf(product?.catId) }
    var error by remember { mutableStateOf<String?>(null) }
    val categories by categoryViewModel.categories.collectAsStateWithLifecycle()
    val title = if (product == null) "Add New Product" else "Update Product"

    // Mở trình chọn ảnh của thiết bị
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val imagePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val path = ImageStorage.save(context, uri)
                if (path != null) img = path else error = "Cannot read the image"
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onClose) {
                        Icon(painterResource(R.drawable.ic_close), contentDescription = "Close")
                    }
                }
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
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormField(name, "Enter product name") { name = it }
            FormField(price, "Enter product price", KeyboardType.Number) { price = it }

            // Xem trước ảnh (chưa chọn thì hiện ảnh mặc định)
            ProductImage(img, Modifier.fillMaxWidth().height(160.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = {
                        imagePicker.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly
                            )
                        )
                    }
                ) {
                    Icon(
                        painterResource(R.drawable.ic_image),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Choose image")
                }
                TextButton(onClick = { img = "" }, enabled = img.isNotEmpty()) {
                    Text("Remove image")
                }
            }
            // Ảnh chọn trong máy là đường dẫn bắt đầu bằng "/", không hiện ở ô link
            FormField(
                if (img.startsWith("/")) "" else img,
                "Or enter image URL",
                KeyboardType.Uri
            ) { img = it }

            FormField(desc, "Enter product description", lines = 4) { desc = it }
            CategoryDropdown(categories.orEmpty(), catId) {
                catId = it
                error = null
            }

            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            ElevatedButton(
                onClick = {
                    val selectedId = categories?.find { it.id == catId }?.id
                    if (selectedId == null) {
                        error = "Please select a category"
                    } else {
                        productViewModel.save(
                            ProductModel(
                                id = product?.id,
                                name = name,
                                price = price.toIntOrNull() ?: 0,
                                img = img.trim(),
                                desc = desc,
                                catId = selectedId
                            )
                        )
                        onClose()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(45.dp)
            ) {
                Text("Save", fontSize = 16.sp)
            }
        }
    }
}

// Danh sách thả xuống gồm các danh mục đã có
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CategoryDropdown(
    categories: List<CategoryModel>,
    selectedId: Int?,
    onSelect: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selected = categories.find { it.id == selectedId }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = selected?.let { "${it.id} - ${it.name}" }.orEmpty(),
            onValueChange = {},
            readOnly = true,
            label = { Text("Category ID") },
            placeholder = {
                Text(if (categories.isEmpty()) "No category yet" else "Select category")
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            categories.forEach { category ->
                DropdownMenuItem(
                    text = { Text("${category.id} - ${category.name}") },
                    onClick = {
                        category.id?.let(onSelect)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun FormField(
    value: String,
    hint: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    lines: Int = 1,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(hint) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = lines == 1,
        minLines = lines,
        maxLines = lines,
        modifier = Modifier.fillMaxWidth()
    )
}
