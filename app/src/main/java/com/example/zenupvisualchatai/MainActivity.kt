package com.example.zenupvisualchatai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.zenupvisualchatai.presentation.chat.ChatScreen
import com.example.zenupvisualchatai.presentation.chat.ChatViewModel
import com.example.zenupvisualchatai.presentation.login.LoginScreen
import com.example.zenupvisualchatai.presentation.login.LoginViewModel
import com.example.zenupvisualchatai.presentation.registro.RegistroScreen
import com.example.zenupvisualchatai.presentation.registro.RegistroViewModel

// depois vamos adicionar imports das outras telas (Login, Registro, etc.)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()

                    // ViewModels (por enquanto de forma simples)
                    val chatViewModel = ChatViewModel()
                    val registroViewModel = RegistroViewModel() // quando trouxermos a tela

                    NavHost(
                        navController = navController,
                        startDestination = "login"    // depois podemos trocar para "login" ou outra
                    ) {

                        composable("login") {
                            val loginViewModel = LoginViewModel()
                            val registroViewModel = RegistroViewModel()

                            LoginScreen(
                                viewModel = loginViewModel,
                                onLoginSucesso =  {usuarioId ->
                                    registroViewModel.setUsuarioId(usuarioId)
                                    navController.navigate("registroDiario") {
                                        popUpTo("registroDiario") { inclusive = true}
                                    }
                                }
                            )
                        }

                        composable("registroDiario") {
                            RegistroScreen(
                                viewModel = registroViewModel,
                                onVoltar = { navController.popBackStack() }
                            )
                        }

                        composable("chat") {
                            ChatScreen(
                                viewModel = chatViewModel,
                                //onVoltar = { navController.popBackStack() }, PRECISA SER CRIADO EM {CHATSCREEN.KT E EM CHATVIEWMODEL.KT}
                                //onIrParaRegistro = { navController.navigate("registroDiario") }
                            )
                        }
                        // Exemplo de como vai ficar quando criarmos a tela de registro:




                        // Exemplo de login, se tiver:
                        /*
                        composable("login") {
                            LoginScreen(
                                onLoginSucesso = { usuarioId ->
                                    registroViewModel.setUsuarioId(usuarioId)
                                    navController.navigate("chat") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                }
                            )
                        }
                        */
                    }
                }
            }
        }
    }
}
