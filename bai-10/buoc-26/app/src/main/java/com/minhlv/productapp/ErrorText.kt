package com.minhlv.productapp

import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException

// Bọc một lời gọi thành Result. Không giữ CancellationException vì coroutine cần nó để hủy.
suspend inline fun <T> safeCall(crossinline block: suspend () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

fun describe(e: Throwable): String = when (e) {
    is HttpException -> "Máy chủ trả về lỗi ${e.code()}"
    is IOException -> "Không kết nối được mạng. Kiểm tra Internet rồi thử lại."
    is SerializationException -> "Dữ liệu từ máy chủ không đúng định dạng."
    else -> e.message ?: "Lỗi không xác định"
}
