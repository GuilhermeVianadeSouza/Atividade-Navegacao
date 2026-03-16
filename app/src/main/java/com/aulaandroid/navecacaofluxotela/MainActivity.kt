package com.aulaandroid.navecacaofluxotela

import android.os.Bundle
import androidx.compose.foundation.layout.Column
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aulaandroid.navecacaofluxotela.screens.LoginScreen
import com.aulaandroid.navecacaofluxotela.screens.MenuScreen
import com.aulaandroid.navecacaofluxotela.ui.theme.NavecacaoFluxoTelaTheme
import com.aulaandroid.navecacaofluxotela.screens.MenuScreen
import com.aulaandroid.navecacaofluxotela.screens.PedidosScreen
import com.aulaandroid.navecacaofluxotela.screens.PerfilScreen
import com.aulaandroid.navecacaofluxotela.screens.PerfilScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavecacaoFluxoTelaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val naveController = rememberNavController()

                    NavHost(
                        navController = naveController,
                        startDestination = "Login"
                    ){
                        composable(route = "Login") {LoginScreen()}

                        composable(route = "Menu") {MenuScreen()}

                        composable(route = "Perfil") {PerfilScreen()}

                        composable(route = "Pedido") {PedidosScreen()}
                    }
                }
            }
        }
    }
}

