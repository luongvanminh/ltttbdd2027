package com.minhlv.thuchanhbuoi1

import android.app.Activity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Hộp thoại thông báo có một nút
@Composable
fun InfoDialog(message: String, buttonText: String = "OK", onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("Thông báo") },
        text = { Text(message) },
        confirmButton = {
            Button(onClick = onClose) { Text(buttonText) }
        }
    )
}

// Bài 25
fun bai25(n: Int) {
    if (n < 2) {
        log("Không có số chẵn nào từ 1 đến $n")
        return
    }
    val sb = StringBuilder()
    for (i in 2..n step 2) {
        sb.append(i).append(' ')
    }
    log(sb.toString().trim())
}

@Composable
fun Bai25Screen(modifier: Modifier = Modifier) {
    var thongBao by remember { mutableStateOf<String?>(null) }

    InputForm(labels = listOf("Nhập số nguyên dương n"), modifier = modifier) { v ->
        val n = v[0].toIntOrNull()
        if (n == null || n < 1) {
            thongBao = "Vui lòng nhập số nguyên dương!!!"
        } else {
            bai25(n)
        }
    }

    thongBao?.let {
        InfoDialog(it, "Nhập lại") { thongBao = null }
    }
}

// Bài 26
fun laSoNguyenTo(n: Int): Boolean {
    if (n < 2) return false
    var i = 2
    while (i * i <= n) {
        if (n % i == 0) return false
        i++
    }
    return true
}

@Composable
fun Bai26Screen(modifier: Modifier = Modifier) {
    var thongBao by remember { mutableStateOf<String?>(null) }

    InputForm(labels = listOf("Nhập số nguyên dương n"), modifier = modifier) { v ->
        val n = v[0].toIntOrNull()
        thongBao = when {
            n == null || n < 1 -> "Vui lòng nhập số nguyên dương!!!"
            laSoNguyenTo(n) -> "$n là số nguyên tố"
            else -> "$n không là số nguyên tố"
        }
    }

    thongBao?.let {
        InfoDialog(it) { thongBao = null }
    }
}

// Bài 27
data class SanPham(val ma: Int, val ten: String, val gia: Int)

val danhSachSanPham = listOf(
    SanPham(1, "Áo thun Nike nam", 650000),
    SanPham(2, "Quần short Adidas nam", 750000),
    SanPham(3, "Vớ thể thao Puma", 150000),
    SanPham(4, "Mũ lưỡi trai Nike", 450000),
    SanPham(5, "Giày chạy bộ Adidas nữ", 2700000)
)

fun tinhTien(soLuong: List<Int>): Long {
    var tong = 0L
    for ((i, sp) in danhSachSanPham.withIndex()) {
        tong += sp.gia.toLong() * soLuong[i]
    }
    return tong
}

@Composable
fun Bai27Screen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val soLuong = remember { mutableStateListOf("", "", "", "", "") }
    var tongTien by remember { mutableStateOf<Long?>(null) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Nhập số lượng mua", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        danhSachSanPham.forEachIndexed { i, sp ->
            OutlinedTextField(
                value = soLuong[i],
                onValueChange = { soLuong[i] = it },
                label = { Text("${sp.ten} (${sp.gia} VNĐ)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            val sl = soLuong.map { (it.toIntOrNull() ?: 0).coerceAtLeast(0) }
            tongTien = tinhTien(sl)
            log("Tổng tiền: $tongTien")
        }) {
            Text("Tính tiền")
        }
    }

    tongTien?.let { tong ->
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Tổng số tiền") },
            text = { Text("Tổng số tiền: $tong VNĐ\nBạn có muốn đặt hàng tiếp không?") },
            confirmButton = {
                Button(onClick = {
                    for (i in soLuong.indices) soLuong[i] = ""    // đặt hàng lại từ đầu
                    tongTien = null
                }) { Text("Yes") }
            },
            dismissButton = {
                Button(onClick = { (context as? Activity)?.finish() }) { Text("No") }
            }
        )
    }
}
