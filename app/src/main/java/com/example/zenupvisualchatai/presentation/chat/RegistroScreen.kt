package com.example.zenupvisualchatai.presentation.registro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(
    viewModel: RegistroViewModel,
    onVoltar: () -> Unit
) {
    val state = viewModel.uiState

    // Quando der sucesso, você pode reagir aqui (ex: mostrar toast, navegar, etc)
    LaunchedEffect(state.sucesso) {
        if (state.sucesso) {
            // Aqui você pode navegar pra outra tela se quiser
            // depois de consumir o sucesso:
            // viewModel.limparSucesso()
        }
    }

    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("Registro Diário") },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = "Como você está hoje?",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // ===== HUMOR =====
            Text(
                text = "Humor: ${state.humor}",
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 8.dp)
            )
            Slider(
                value = state.humor.toFloat(),
                onValueChange = { viewModel.onHumorChange(it.toInt()) },
                valueRange = 0f..10f,
                steps = 10 - 1,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "0 = muito ruim, 10 = excelente",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ===== ENERGIA =====
            Text(
                text = "Energia: ${state.energia}",
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 8.dp)
            )
            Slider(
                value = state.energia.toFloat(),
                onValueChange = { viewModel.onEnergiaChange(it.toInt()) },
                valueRange = 0f..10f,
                steps = 10 - 1,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "0 = exausto, 10 = cheio de energia",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ===== ESTRESSE =====
            Text(
                text = "Estresse: ${state.estresse}",
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 8.dp)
            )
            Slider(
                value = state.estresse.toFloat(),
                onValueChange = { viewModel.onEstresseChange(it.toInt()) },
                valueRange = 0f..10f,
                steps = 10 - 1,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "0 = tranquilo, 10 = muito estressado",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ===== Mensagens de erro/sucesso =====
            if (state.error != null) {
                Text(
                    text = state.error ?: "",
                    color = Color.Red,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            if (state.sucesso) {
                Text(
                    text = "Registro salvo com sucesso!",
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ===== Botão de registrar =====
            Button(
                onClick = { viewModel.registrarDiario() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                enabled = !state.isLoading
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Registrar")
                }
            }
        }
    }
}
