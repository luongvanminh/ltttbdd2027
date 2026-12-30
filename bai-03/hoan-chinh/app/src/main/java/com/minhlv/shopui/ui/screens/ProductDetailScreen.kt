package com.minhlv.shopui.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.shopui.data.Product
import com.minhlv.shopui.ui.components.DetailBody
import com.minhlv.shopui.ui.components.ProductGallery
import com.minhlv.shopui.ui.components.ProductSpecs
import com.minhlv.shopui.ui.components.ProductTags
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(p: Product, onBack: () -> Unit) {
    var qty by remember { mutableIntStateOf(1) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(p.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            BottomAppBar(
                actions = {
                    IconButton(onClick = { if (qty > 1) qty-- }) {
                        Icon(Icons.Default.Remove, contentDescription = "Less")
                    }
                    Text("$qty")
                    IconButton(onClick = { qty++ }) {
                        Icon(Icons.Default.Add, contentDescription = "More")
                    }
                },
                floatingActionButton = {
                    ExtendedFloatingActionButton(
                        onClick = {
                            scope.launch { snackbar.showSnackbar("Added $qty x ${p.name}") }
                        }
                    ) { Text("Add to cart") }
                }
            )
        }
    ) { innerPadding ->
        Box(Modifier.padding(innerPadding)) {
            DetailBody(
                gallery = { m -> ProductGallery(p, m) },
                info = { m ->
                    Column(m, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "$%.2f".format(p.price),
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text("${p.category}  ·  ★ %.1f".format(p.rating))
                        ProductTags()
                        ProductSpecs()
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "A short description of ${p.name}. Replace it with real text later.",
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            )
        }
    }
}
