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
    val humor: Int = 5,
    val energia: Int = 5,
    val estresse: Int = 5,
    val dataRegistro: LocalDate = LocalDate.now(),
    val usuarioId: Long? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val sucesso: Boolean = false,
    val ultimoRegistro: RegristroDiarioResponse? = null
)

class RegistroViewModel(
    private val repository: RegistroRepository = RegistroRepository()
) : ViewModel() {

    var uiState by mutableStateOf(RegistroUiState())
        private set

    // ===== Handlers dos sliders =====
    fun onHumorChange(valor: Int) {
        uiState = uiState.copy(humor = valor.coerceIn(0, 10))
    }

    fun onEnergiaChange(valor: Int) {
        uiState = uiState.copy(energia = valor.coerceIn(0, 10))
    }

    fun onEstresseChange(valor: Int) {
        uiState = uiState.copy(estresse = valor.coerceIn(0, 10))
    }

    // ===== Chamada para registrar no backend =====
    fun registrarDiario() {
        val usuarioId = uiState.usuarioId
        if (usuarioId == null) {
            uiState = uiState.copy(
                error = "Usuário não encontrado. Faça login novamente."
            )
            return
        }

        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true,
                error = null,
                sucesso = false
            )

            try {
                val request = RegristroDiarioRequest(
                    humor = uiState.humor,
                    energia = uiState.energia,
                    estresse = uiState.estresse
                )

                val resposta = repository.registrarCheckIn(request)

                uiState = uiState.copy(
                    isLoading = false,
                    sucesso = true,
                    ultimoRegistro = resposta
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    error = e.message ?: "Erro ao registrar diário"
                )
            }
        }
    }

    // ===== Utilitários =====
    fun setUsuarioId(id: Long) {
        uiState = uiState.copy(usuarioId = id)
    }

    fun limparErro() {
        uiState = uiState.copy(error = null)
    }

    fun limparSucesso() {
        uiState = uiState.copy(sucesso = false)
    }
}
