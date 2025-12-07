package com.example.zenupvisualchatai.data.model.ui

data class LoginUiState(
    val email: String = "",
    val senha: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val sucesso: Boolean = false,
    val token: String? = null,
    val usuarioId: Long? = null
)
