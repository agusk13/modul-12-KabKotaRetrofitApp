package com.inspektorat.agusk.kabkotaretrofitapp.retrofit

import com.inspektorat.agusk.kabkotaretrofitapp.response.KabKotaResponse
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("api/read_kabkota.php")
    fun getListUsers(): Call<KabKotaResponse>
}