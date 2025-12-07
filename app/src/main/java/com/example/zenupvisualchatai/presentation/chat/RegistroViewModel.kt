package com.example.zenupvisualchatai.presentation.registro

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zenupvisualchatai.data.model.requests.RegristroDiarioRequest
import com.example.zenupvisualchatai.data.model.responses.RegristroDiarioResponse
import com.example.zenupvisualchatai.data.repository.RegistroRepository
import kotlinx.coroutines.launch
import java.time.LocalDate

data class RegistroUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val sucesso: Boolean = false,
    val registroCriado: RegristroDiarioResponse? = null,
    val usuarioId: Long = 0L
)

class RegistroViewModel(
    private val repository: RegistroRepository = RegistroRepository()
) : ViewModel() {

    var uiState by mutableStateOf(RegistroUiState())
        private set

    fun registrarCheckIn(mensagem: String) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                error = null,
                sucesso = false
            )

            try {
                val request = RegristroDiarioRequest(
                    mensagem = mensagem,
                    dataRegistro = LocalDate.now().toString(), // ajuste se precisar
                    usuarioId = uiState.usuarioId
                )

                val response = repository.registrarCheckIn(request)

                uiState = uiState.copy(
                    isLoading = false,
                    sucesso = true,
                    registroCriado = response
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Erro ao registrar diário"
                )
            }
        }
    }

    fun setUsuarioId(id: Long) {
        uiState = uiState.copy(usuarioId = id)
    }

    fun limparErro() {
        uiState = uiState.copy(error = null)
    }
}
