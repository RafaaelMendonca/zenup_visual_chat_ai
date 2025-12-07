package com.example.zenupvisualchatai.presentation.login// ajuste o package se estiver diferente

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zenupvisualchatai.data.model.ui.LoginUiState
import com.example.zenupvisualchatai.data.repository.LoginRepository
import com.example.zenupvisualchatai.data.network.retrofit.ApiClient
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: LoginRepository = LoginRepository()
) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onEmailChange(novoEmail: String) {
        uiState = uiState.copy(email = novoEmail)
    }

    fun onSenhaChange(novaSenha: String) {
        uiState = uiState.copy(senha = novaSenha)
    }

    fun limparErro() {
        uiState = uiState.copy(error = null)
    }

    fun limparSucesso() {
        uiState = uiState.copy(sucesso = false)
    }

    /**
     * onSucesso: callback pra MainActivity navegar para o chat
     * passando o id do usuário.
     */
    fun login(onSucesso: (Long) -> Unit) {
        val email = uiState.email.trim()
        val senha = uiState.senha.trim()

        if (email.isBlank() || senha.isBlank()) {
            uiState = uiState.copy(error = "Preencha e-mail e senha.")
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                error = null,
                sucesso = false
            )

            try {
                val resposta = repository.login(email, senha)

                // guardar token globalmente para as próximas chamadas
                ApiClient.authToken = resposta.token

                uiState = uiState.copy(
                    isLoading = false,
                    sucesso = true,
                    token = resposta.token,
                    usuarioId = resposta.id
                )

                onSucesso(resposta.id)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Erro ao fazer login"
                )
            }
        }
    }
}
