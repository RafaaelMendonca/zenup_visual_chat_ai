package com.example.zenupvisualchatai.data.api.endpoints

import com.example.zenupvisualchatai.data.model.requests.ChatRequest
import com.example.zenupvisualchatai.data.model.requests.LoginRequest
import com.example.zenupvisualchatai.data.model.requests.ChatAuthRequest
import com.example.zenupvisualchatai.data.model.requests.RegristroDiarioRequest
import com.example.zenupvisualchatai.data.model.responses.*
import retrofit2.Response
import retrofit2.http.*

interface ZenUpApi {

    // LOGIN DO USUÁRIO (email + senha)
    @POST("api/mobile/login")
    suspend fun login(@Body req: LoginRequest): Response<LoginResponse>

    // LOGIN TÉCNICO DO CHAT (chave)
    @POST("api/login")
    suspend fun loginChat(@Body req: ChatAuthRequest): Response<LoginResponse>

    @POST("api/chat")
    suspend fun chat(@Body req: ChatRequest): Response<ChatResponse>

    @POST("api/registro_diario")
    suspend fun registrarDiario(
        @Body req: RegristroDiarioRequest
    ): Response<RegristroDiarioResponse>

    @GET("api/resumo/{id_usuario}")
    suspend fun resumo(
        @Path("id_usuario") id: Long
    ): Response<ResumoResponse>
}
