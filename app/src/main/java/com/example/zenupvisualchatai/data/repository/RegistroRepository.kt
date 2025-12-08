package com.example.zenupvisualchatai.data.repository

import com.example.zenupvisualchatai.data.api.endpoints.ZenUpApi
import com.example.zenupvisualchatai.data.model.requests.RegristroDiarioRequest
import com.example.zenupvisualchatai.data.model.responses.RegristroDiarioResponse
import com.example.zenupvisualchatai.data.network.retrofit.ApiClient
import java.io.IOException

class RegistroRepository(
    private val apiService: ZenUpApi = ApiClient.api
) {

    suspend fun registrarCheckIn(request: RegristroDiarioRequest): RegristroDiarioResponse {
        val response = apiService.registrarDiario(request)

        if (response.isSuccessful) {
            return response.body()
                ?: throw IOException("Resposta de registro diário vazia.")
        } else {
            val errorBody = response.errorBody()?.string() ?: "Erro desconhecido"
            val errorMessage = "Erro HTTP ${response.code()}: $errorBody"
            throw IOException(errorMessage)
        }
    }
}
