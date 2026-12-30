package com.minhlv.thuchanhbuoi1

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

const val TAG = "BT1"

// Ghi một dòng ra Logcat (lọc bằng tag:BT1)
fun log(message: String) {
    Log.d(TAG, message)
}

// In dòng ngăn cách giữa các bài
fun tieuDe(ten: String) {
    log("===== $ten =====")
}

// Biểu mẫu: mỗi nhãn là một ô nhập; bấm nút thì trả về các chuỗi đã nhập
@Composable
fun InputForm(
    labels: List<String>,
    modifier: Modifier = Modifier,
    buttonText: String = "Chạy",
    onSubmit: (List<String>) -> Unit
) {
    val values = remember {
        mutableStateListOf<String>().apply { repeat(labels.size) { add("") } }
    }

    Column(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        labels.forEachIndexed { i, label ->
            OutlinedTextField(
                value = values[i],
                onValueChange = { values[i] = it },
                label = { Text(label) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
        }
        Button(onClick = { onSubmit(values.toList()) }) {
            Text(buttonText)
        }
    }
}
