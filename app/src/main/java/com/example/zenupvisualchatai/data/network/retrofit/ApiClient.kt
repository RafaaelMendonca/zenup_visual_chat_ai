package com.example.zenupvisualchatai.data.network.retrofit

import com.example.zenupvisualchatai.data.api.endpoints.ZenUpApi
import com.example.zenupvisualchatai.data.network.okHttp.provideOkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    // IMPORTANTE: use sempre o IP do host do PC para o emulador
    private const val BASE_URL = "http://10.0.2.2:3000/"

    // Token recebido no login e reutilizado nas chamadas seguintes
    var authToken: String? = null

    private val client by lazy {
        provideOkHttpClient { authToken }
    }

    val api: ZenUpApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ZenUpApi::class.java)
    }
}
