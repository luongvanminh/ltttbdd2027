@file:OptIn(ExperimentalCupertinoApi::class)

package com.minhlv.thuchanhbuoi9.page.common

import androidx.compose.runtime.Composable
import com.minhlv.thuchanhbuoi9.data.model.CategoryModel
import com.minhlv.thuchanhbuoi9.data.model.ProductModel
import io.github.robinpcrd.cupertino.CupertinoText
import io.github.robinpcrd.cupertino.ExperimentalCupertinoApi
import io.github.robinpcrd.cupertino.section.CupertinoSection
import io.github.robinpcrd.cupertino.section.SectionItem
import io.github.robinpcrd.cupertino.theme.CupertinoTheme

// Ảnh và thông tin chung của sản phẩm (đặt trong Column)
@Composable
fun ProductInfo(product: ProductModel, category: CategoryModel?, moreImages: List<String>) {
    // Hình chính đứng đầu, sau đó là các hình chụp thêm
    ProductGallery(listOf(product.img) + moreImages)
    CupertinoSection(title = { CupertinoText("Information") }) {
        SectionItem {
            CupertinoText(product.name, style = CupertinoTheme.typography.title2)
        }
        SectionItem(
            trailingContent = { CupertinoText("\$${product.price}") }
        ) {
            CupertinoText("Price")
        }
        SectionItem(
            trailingContent = { CupertinoText(product.stock.toString()) }
        ) {
            CupertinoText("In stock")
        }
        SectionItem(
            trailingContent = {
                CupertinoText(category?.let { "${it.id} - ${it.name}" } ?: "N/A")
            }
        ) {
            CupertinoText("Category")
        }
    }
}

@Composable
fun ProductDescription(product: ProductModel) {
    CupertinoSection(title = { CupertinoText("Description") }) {
        SectionItem {
            CupertinoText(product.desc.ifBlank { "No description" })
        }
    }
}
