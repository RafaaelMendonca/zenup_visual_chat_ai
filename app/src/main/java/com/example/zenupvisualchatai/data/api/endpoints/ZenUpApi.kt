package com.example.zenupvisualchatai.data.api.endpoints

import com.example.zenupvisualchatai.data.model.requests.ChatRequest
import com.example.zenupvisualchatai.data.model.requests.LoginRequest
import com.example.zenupvisualchatai.data.model.requests.ChatAuthRequest
//import com.example.zenupvisualchatai.data.model.requests.Reg
import com.example.zenupvisualchatai.data.model.requests.RegristroDiarioRequest
import com.example.zenupvisualchatai.data.model.responses.ChatResponse
import com.example.zenupvisualchatai.data.model.responses.LoginResponse
//import com.example.zenupvisualchatai.data.model.responses.RegistroDiarioResponse
import com.example.zenupvisualchatai.data.model.responses.RegristroDiarioResponse
import com.example.zenupvisualchatai.data.model.responses.ResumoResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ZenUpApi {

    // LOGIN DO USUÁRIO (email + senha)
    @POST("api/login")
    suspend fun login(
        @Body req: LoginRequest
    ): Response<LoginResponse>

    // LOGIN TÉCNICO DO CHAT (chave da API do chatbot)
    @POST("api/login")
    suspend fun loginChat(
        @Body req: ChatAuthRequest
    ): Response<LoginResponse>

    @POST("api/chat")
    suspend fun chat(
        @Body req: ChatRequest
    ): Response<ChatResponse>

    @POST("api/registro_diario")
    suspend fun registrarDiario(
        @Body req: RegristroDiarioRequest
    ): Response<RegristroDiarioResponse>

    @GET("api/resumo/{id_usuario}")
    suspend fun resumo(
        @Path("id_usuario") id: Long
    ): Response<ResumoResponse>
}
