package com.minhlv.thuchanhonline2.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.minhlv.thuchanhonline2.component.LikeCard
import com.minhlv.thuchanhonline2.component.SwipeToDelete
import com.minhlv.thuchanhonline2.model.Product
import com.minhlv.thuchanhonline2.model.ShopViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(viewModel: ShopViewModel, onOpenPhoto: (Int) -> Unit) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Xóa xong thì hiện thanh báo có nút Hoàn tác
    val removeWithUndo: (Product) -> Unit = { product ->
        viewModel.remove(product.id)
        scope.launch {
            // Đóng thanh báo cũ, không bắt người dùng chờ
            snackbarHostState.currentSnackbarData?.dismiss()
            val result = snackbarHostState.showSnackbar(
                message = "Đã xóa ${product.name}",
                actionLabel = "Hoàn tác",
                duration = SnackbarDuration.Long
            )
            if (result == SnackbarResult.ActionPerformed) viewModel.undoRemove()
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Cửa hàng thể thao") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        PullToRefreshBox(
            isRefreshing = uiState.isRefreshing,
            onRefresh = viewModel::refresh,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Dòng trống ở đầu: thẻ thứ nhất trở lại thì hiện ngay, không bị khuất phía trên
                item(key = "top") { Spacer(Modifier) }
                items(uiState.products, key = { it.id }) { product ->
                    SwipeToDelete(
                        onDelete = { removeWithUndo(product) },
                        // Các thẻ còn lại trượt lên chỗ trống
                        modifier = Modifier.animateItem()
                    ) {
                        LikeCard(
                            product = product,
                            liked = product.id in uiState.likedIds,
                            onOpen = { onOpenPhoto(product.id) },
                            onLike = { viewModel.like(product.id) },
                            onToggleLike = { viewModel.toggleLike(product.id) },
                            onRemove = { removeWithUndo(product) }
                        )
                    }
                }
            }
        }
    }
}
