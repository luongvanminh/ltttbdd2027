package com.minhlv.thuchanhbuoi1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.minhlv.thuchanhbuoi1.ui.theme.ThucHanhBuoi1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Các bài chỉ cần code: gọi hàm, xem kết quả ở Logcat
        chayCacBai()

        setContent {
            ThucHanhBuoi1Theme(darkTheme = false, dynamicColor = false) {
                Scaffold { innerPadding ->
                    val m = Modifier.padding(innerPadding)
                    // Bài cần nhập liệu hoặc AlertDialog: chỉ bỏ // ở MỘT dòng
                    Bai1Screen(m)
                    // Bai25Screen(m)
                    // Bai26Screen(m)
                    // Bai27Screen(m)
                }
            }
        }
    }
}
