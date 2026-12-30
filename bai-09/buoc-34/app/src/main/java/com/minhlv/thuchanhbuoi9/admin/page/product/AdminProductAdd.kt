@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.admin.page.product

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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minhlv.thuchanhbuoi9.admin.data.ImageStorage
import com.minhlv.thuchanhbuoi9.admin.viewmodel.AdminProductViewModel
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import com.minhlv.thuchanhbuoi9.data.viewmodel.CategoryViewModel
import com.minhlv.thuchanhbuoi9.page.common.ProductImage
import io.github.robinpcrd.cupertino.CupertinoButton
import io.github.robinpcrd.cupertino.CupertinoButtonDefaults
import io.github.robinpcrd.cupertino.CupertinoDropdownMenu
import io.github.robinpcrd.cupertino.CupertinoIcon
import io.github.robinpcrd.cupertino.CupertinoIconButton
import io.github.robinpcrd.cupertino.CupertinoScaffold
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.CupertinoTopAppBar
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.MenuPickerAction
import io.github.robinpcrd.cupertino.icons.CupertinoIcons
import io.github.robinpcrd.cupertino.icons.outlined.Photo
import io.github.robinpcrd.cupertino.icons.outlined.Xmark
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionDropdownMenu
import io.github.robinpcrd.cupertino.section.SectionScope
import io.github.robinpcrd.cupertino.section.SectionTextField
import io.github.robinpcrd.cupertino.theme.CupertinoColors
import io.github.robinpcrd.cupertino.theme.CupertinoTheme
import io.github.robinpcrd.cupertino.theme.systemRed
import kotlinx.coroutines.launch

@Composable
fun AdminProductAdd(
    product: ProductModel?,            // null: thêm mới
    onClose: () -> Unit,
    adminViewModel: AdminProductViewModel = viewModel(),
    categoryViewModel: CategoryViewModel = viewModel()
) {
    var name by rememberSaveable { mutableStateOf(product?.name.orEmpty()) }
    var price by rememberSaveable { mutableStateOf(product?.price?.toString().orEmpty()) }
    var stock by rememberSaveable { mutableStateOf(product?.stock?.toString().orEmpty()) }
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
            CupertinoSection(title = { CupertinoText("Product") }) {
                SectionTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { CupertinoText("Enter product name") },
                    singleLine = true
                )
                SectionTextField(
                    value = price,
                    onValueChange = { price = it },
                    placeholder = { CupertinoText("Enter product price") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                SectionTextField(
                    value = stock,
                    onValueChange = { stock = it },
                    placeholder = { CupertinoText("Enter stock quantity") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }

            CupertinoSection(title = { CupertinoText("Image") }) {
                // Xem trước ảnh (chưa chọn thì hiện ảnh mặc định)
                ProductImage(
                    img,
                    Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .padding(8.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CupertinoButton(
                        onClick = {
                            imagePicker.launch(
                                PickVisualMediaRequest(
                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                )
                            )
                        },
                        colors = CupertinoButtonDefaults.plainButtonColors()
                    ) {
                        CupertinoIcon(
                            CupertinoIcons.Outlined.Photo,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        CupertinoText("Choose image")
                    }
                    CupertinoButton(
                        onClick = { img = "" },
                        enabled = img.isNotEmpty(),
                        colors = CupertinoButtonDefaults.plainButtonColors()
                    ) {
                        CupertinoText("Remove image")
                    }
                }
                // Ảnh chọn trong máy là đường dẫn bắt đầu bằng "/", không hiện ở ô link
                SectionTextField(
                    value = if (img.startsWith("/")) "" else img,
                    onValueChange = { img = it },
                    placeholder = { CupertinoText("Or enter image URL") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                    singleLine = true
                )
            }

            CupertinoSection(title = { CupertinoText("Description") }) {
                SectionTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    placeholder = { CupertinoText("Enter product description") },
                    minLines = 4,
                    maxLines = 4
                )
            }

            CupertinoSection(title = { CupertinoText("Category") }) {
                CategoryDropdown(categories.orEmpty(), catId) {
                    catId = it
                    error = null
                }
            }

            error?.let {
                CupertinoText(
                    it,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = CupertinoColors.systemRed
                )
            }

            CupertinoButton(
                onClick = {
                    val selectedId = categories?.find { it.id == catId }?.id
                    val priceValue = price.toIntOrNull()
                    val stockValue = stock.toIntOrNull()
                    // Kiểm tra dữ liệu trước khi lưu
                    error = when {
                        name.isBlank() -> "Please enter product name"
                        priceValue == null || priceValue < 0 ->
                            "Price must be a whole number (0 or more)"
                        stockValue == null || stockValue < 0 ->
                            "Stock must be a whole number (0 or more)"
                        selectedId == null -> "Please select a category"
                        else -> null
                    }
                    if (error == null && priceValue != null &&
                        stockValue != null && selectedId != null
                    ) {
                        adminViewModel.save(
                            ProductModel(
                                id = product?.id,
                                name = name.trim(),
                                price = priceValue,
                                img = img.trim(),
                                desc = desc,
                                catId = selectedId,
                                stock = stockValue
                            )
                        )
                        onClose()
                    }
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

// Danh sách thả xuống kiểu iOS gồm các danh mục đã có
@Composable
private fun SectionScope.CategoryDropdown(
    categories: List<CategoryModel>,
    selectedId: Int?,
    onSelect: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selected = categories.find { it.id == selectedId }
    val hint = if (categories.isEmpty()) "No category yet" else "Select category"

    SectionDropdownMenu(
        onClick = { expanded = true },
        selectedLabel = {
            CupertinoText(selected?.let { "${it.id} - ${it.name}" } ?: hint)
        },
        title = { CupertinoText("Category ID") }
    ) { menuPadding ->
        CupertinoDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            paddingValues = menuPadding
        ) {
            categories.forEach { category ->
                MenuPickerAction(
                    isSelected = category.id == selectedId,
                    onClick = {
                        category.id?.let(onSelect)
                        expanded = false
                    }
                ) {
                    CupertinoText("${category.id} - ${category.name}")
                }
            }
        }
    }
}
