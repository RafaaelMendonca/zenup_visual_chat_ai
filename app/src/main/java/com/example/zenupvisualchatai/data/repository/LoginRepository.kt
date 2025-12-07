package com.example.zenupvisualchatai.data.repository

import com.example.zenupvisualchatai.data.api.endpoints.ZenUpApi
import com.example.zenupvisualchatai.data.model.requests.LoginRequest
import com.example.zenupvisualchatai.data.model.responses.LoginResponse
import com.example.zenupvisualchatai.data.network.retrofit.ApiClient

class LoginRepository {
    private val apiService: ZenUpApi = ApiClient.api

    suspend fun login(email: String, password: String): LoginResponse {
        val request = LoginRequest(email = email, senha = password)

        val response = apiService.login(request)

        if (response.isSuccessful) {
            return response.body() ?: throw Exception("Resposta vazia do servidor")
        } else {
            throw Exception(
                "Erro ao fazer login: ${response.code()} - ${response.errorBody()?.string()}"
            )
        }
    }
}
