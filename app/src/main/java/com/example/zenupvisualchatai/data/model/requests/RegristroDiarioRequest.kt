package com.example.zenupvisualchatai.data.model.requests

data class RegristroDiarioRequest (
    val mensagem: String,
    val dataRegistro: String,
    val usuarioId: Long
)