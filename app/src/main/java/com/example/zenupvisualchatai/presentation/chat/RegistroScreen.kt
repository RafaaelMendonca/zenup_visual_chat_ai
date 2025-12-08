package com.example.zenupvisualchatai.presentation.registro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
    var mensagem by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }

    // mostra erro / sucesso
    LaunchedEffect(state.error, state.sucesso) {
        state.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.limparErro()
        }
        if (state.sucesso) {
            snackbarHostState.showSnackbar("Registro criado com sucesso!")
            mensagem = ""
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Registro diário",
                        fontSize = 50.sp,
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        },
        containerColor = Color(0xFFF8F1FF) // fundo rosinha parecido com o projeto antigo
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // textos de topo
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Como você está hoje?",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Escreva um pouco sobre o seu dia.",
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // área grande do diário
            OutlinedTextField(
                value = mensagem,
                onValueChange = { mensagem = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                placeholder = { Text("Digite aqui seu registro diário...") },
                minLines = 8,
                maxLines = 10
            )

            Spacer(modifier = Modifier.height(16.dp))

            // botão registrar
            Button(
                onClick = {
                    if (mensagem.isNotBlank() && !state.isLoading) {
                        viewModel.registrarCheckIn(mensagem)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(24.dp),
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
