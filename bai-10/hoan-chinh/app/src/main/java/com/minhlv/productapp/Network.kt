package com.minhlv.productapp

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object Network {
    // Thay xxxxxxxx bằng mã trong địa chỉ MockAPI của bạn
    private const val MOCK_URL = "https://xxxxxxxx.mockapi.io/api/v1/"
    private const val DUMMY_URL = "https://dummyjson.com/"

    private val json = Json {
        ignoreUnknownKeys = true   // bỏ qua trường lạ trong JSON
        coerceInputValues = true   // null hoặc giá trị lạ thì dùng giá trị mặc định
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY   // in cả nội dung ra Logcat
        })
        .build()

    private fun retrofit(baseUrl: String) = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val mockApi: ProductApi by lazy { retrofit(MOCK_URL).create(ProductApi::class.java) }
    val dummyApi: DummyApi by lazy { retrofit(DUMMY_URL).create(DummyApi::class.java) }
}
