package com.minhlv.thuchanhbuoi5.page

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.minhlv.thuchanhbuoi5.conf.TitleStyle
import com.minhlv.thuchanhbuoi5.conf.URL_IMG
import com.minhlv.thuchanhbuoi5.data.model.Account

@Composable
fun HomeScreen(
    account: Account?,            // null: chưa có tài khoản
    onRegister: () -> Unit,       // bấm nút Register
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AssetImage(
            path = URL_IMG + "banner.png",
            contentDescription = "Banner",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        )
        Spacer(Modifier.height(24.dp))
        Text("Home page", style = TitleStyle)
        Spacer(Modifier.height(16.dp))

        if (account != null) {
            Text("Hello, ${account.fullName}")
        } else {
            Text("You have not registered yet")
            Spacer(Modifier.height(8.dp))
            Button(onClick = onRegister) {
                Text("Register")
            }
        }
    }
}
