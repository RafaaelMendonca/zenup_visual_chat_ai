package com.example.zenupvisualchatai.data.network.retrofit

import com.example.zenupvisualchatai.data.api.endpoints.ZenUpApi
import com.example.zenupvisualchatai.data.network.okHttp.provideOkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.zenupvisualchatai.data.model.requests.LoginRequest
import com.example.zenupvisualchatai.data.model.responses.LoginResponse
import java.io.IOException

class AuthRepository (
    private val apiService: ZenUpApi = ApiClient.api
) {
    // FAZER LOGIN

    suspend fun login(request: LoginRequest): LoginResponse {
        val response = apiService.login(request)

        if (response.isSuccessful) {
            return response.body()
                ?: throw IOException("Resposta de login vazia.")
        } else {
            val errorBody = response.errorBody()?.string()?:"Erro desconhecido"
            val errorMessage = "Error HTTP ${response.code()}: $errorBody"
            throw IOException(errorMessage)
        }
    }
}