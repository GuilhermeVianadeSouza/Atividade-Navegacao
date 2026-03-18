package com.aulaandroid.navecacaofluxotela

import android.icu.number.Scale.none
import android.os.Bundle
import androidx.compose.foundation.layout.Column
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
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
                        startDestination = "Login",
                        exitTransition = {
                            slideOutOfContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(2000)
                            ) + fadeOut(animationSpec = tween(2000))
                        },
                        enterTransition = {
                            slideIntoContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(2000)
                            ) + fadeIn(animationSpec = tween (500))
                        }
                    ){
                        composable(
                            route = "Login",
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween (2000)
                                )
                            }
                        )
                        {
                            LoginScreen(
                                navController = naveController
                        )}

                        composable(route = "Menu") {MenuScreen(
                            navController = naveController
                        )}

                        composable(
                            route = "Perfil/{nome}/{idade}",
                            arguments = listOf(
                                navArgument("nome"){
                                    type = NavType.StringType
                                },
                                navArgument("idade"){
                                    type = NavType.IntType
                                }
                            )
                        ) { navBackStackEntry ->
                            val nome = navBackStackEntry.
                            arguments?.getString("nome")

                            val idade = navBackStackEntry.
                            arguments?.getInt("idade")

                            PerfilScreen(
                                navController = naveController,
                                nome = nome!!,
                                idade = idade!!
                        )}

                        composable(
                            route = "Pedido?numeroPedido={numeroPedido}",
                            arguments = listOf(
                                navArgument("numeroPedido"){
                                    defaultValue = "Sem Pedidos"
                                }
                            )
                        )
                        { val numeroPedido = it.arguments?.getString("numeroPedido")

                            PedidosScreen(
                                navController = naveController,
                                numeroPedido = numeroPedido!!
                        )
                        }
                    }
                }
            }
        }
    }
}

