package com.example.testenav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "home"
            ) {
                composable("home") {
                    Home(navController)
                }
                composable("pista01") {
                    Tela(
                        nomeDaTela = "Pista 01: Sou redonda, mas não sou bola.",
                        clickAnterior = { navController.popBackStack() },
                        clickProximo = { navController.navigate("pista02") }
                    )
                }
                composable("pista02") {
                    Tela(
                        nomeDaTela = "Pista 02: Tenho dentes, mas não mordo.",
                        clickAnterior = { navController.popBackStack() },
                        clickProximo = { navController.navigate("pista03") }
                    )
                }
                composable("pista03") {
                    Tela(
                        nomeDaTela = "Pista 03: Quanto mais seco, mais úmido fico.",
                        clickAnterior = { navController.popBackStack() },
                        clickProximo = { navController.navigate("treasure") }
                    )
                }
                composable("treasure") {
                    TreasureScreen(navController)
                }
            }
        }
    }
}

@Composable
fun Tela(
    nomeDaTela: String,
    clickAnterior: () -> Unit,
    clickProximo: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = nomeDaTela,
            fontSize = 28.sp,
            textAlign = TextAlign.Center,
            lineHeight = 34.sp
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = clickProximo) {
            Text("Próxima Pista")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = clickAnterior) {
            Text("Voltar")
        }
    }
}

@Composable
fun Home(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Caça ao Tesouro",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = { navController.navigate("pista01") }) {
            Text("Iniciar aventura", fontSize = 18.sp)
        }
    }
}

@Composable
fun TreasureScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Parabéns!",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Você encontrou o tesouro!",
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            navController.navigate("home") {
                popUpTo("home") { inclusive = true }
            }
        }) {
            Text("Jogar novamente")
        }
    }
}