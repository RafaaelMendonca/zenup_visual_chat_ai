package com.example.zenupvisualchatai.presentation.login

data class LoginUiState(
    val email: String = "",
    val senha: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val usuarioId: Long? = null,
    val loginSucesso: Boolean = false
)
