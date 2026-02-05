package com.mutipuga.core.network

import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("endpoint_contoh")
    suspend fun testKoneksi(): Response<Any>
}