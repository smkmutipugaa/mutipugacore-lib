package com.mutipuga.core.network

import com.mutipuga.core.utils.Constants.BASE_URL
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.*

object AppHelper {
    // --- Masukkan semua kode helper yang kamu kirim tadi di sini ---
    // Pastikan import mengarah ke com.mutipuga.core

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    // ... (lanjutkan dengan fungsi showToast, move, toRupiah, dll)
}