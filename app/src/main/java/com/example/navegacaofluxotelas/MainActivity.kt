package com.example.navegacaofluxotelas


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navegacaofluxotelas.screens.LoginScreen
import com.example.navegacaofluxotelas.screens.MenuScreen
import com.example.navegacaofluxotelas.screens.PedidosScreeen
import com.example.navegacaofluxotelas.screens.PerfilScreen
import com.example.navegacaofluxotelas.ui.theme.NavegacaoFluxoTelasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacaoFluxoTelasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "Login"
                    ){
                        composable(route = "login") {LoginScreen(navController = navController)}

                        composable (route = "Menu"){ MenuScreen(navController = navController) }

                        composable (route = "Perfil/{nome}"){

                            val nome = it.arguments?.getString("nome")
                            PerfilScreen(navController = navController,
                            nome = nome!!

                            ) }

                        composable(
                            route = "Pedidos?numeroPedido={numeroPedido}",
                            arguments = listOf(navArgument("numeroPedido"){
                                defaultValue = "Sem Pedidos"
                            }
                            )
                        ) {
                            val numeroPedido = it.arguments?.getString("numeroPedido")
                            PedidosScreeen(navController = navController,
                            numeroPedido = numeroPedido!!
                        )
                        }
                    }
                }
            }
        }
    }
}


