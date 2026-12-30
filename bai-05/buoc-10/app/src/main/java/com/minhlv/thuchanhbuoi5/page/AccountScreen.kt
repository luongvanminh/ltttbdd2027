package com.minhlv.thuchanhbuoi5.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi5.data.model.Account

@Composable
fun AccountScreen(
    account: Account?,
    onRegister: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (account == null) {
        NoAccount(onRegister, modifier)
    } else {
        // Bước 13 sẽ thay dòng này bằng thông tin đầy đủ
        Text("Hello, ${account.fullName}", modifier)
    }
}

// Chưa có tài khoản
@Composable
private fun NoAccount(onRegister: () -> Unit, modifier: Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Filled.AccountCircle,
            contentDescription = null,
            modifier = Modifier.size(96.dp),
            tint = MaterialTheme.colorScheme.outline
        )
        Text("No account yet")
        Spacer(Modifier.height(8.dp))
        Button(onClick = onRegister) {
            Text("Register")
        }
    }
}
