package com.github.JoaoHotz.spacealert

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.github.JoaoHotz.spacealert.screens.TelaDetalheAlerta
import com.github.JoaoHotz.spacealert.screens.TelaListaAlertas
import com.github.JoaoHotz.spacealert.screens.TelaPrincipal
import com.github.JoaoHotz.spacealert.screens.TelaSobre
import com.github.JoaoHotz.spacealert.ui.theme.SpaceAlertTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpaceAlertTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "principal"
                    ) {
                        composable(route = "principal") {
                            TelaPrincipal(
                                modifier = Modifier.padding(innerPadding),
                                navController = navController
                            )
                        }
                        composable(route = "listaAlertas") {
                            TelaListaAlertas(
                                modifier = Modifier.padding(innerPadding),
                                navController = navController
                            )
                        }
                        composable(
                            route = "detalheAlerta/{alertaId}",
                            arguments = listOf(
                                navArgument("alertaId") { type = NavType.IntType }
                            )
                        ) {
                            val alertaId = it.arguments?.getInt("alertaId") ?: 1
                            TelaDetalheAlerta(
                                modifier = Modifier.padding(innerPadding),
                                navController = navController,
                                alertaId = alertaId
                            )
                        }
                        composable(route = "sobre") {
                            TelaSobre(
                                modifier = Modifier.padding(innerPadding),
                                navController = navController
                            )
                        }
                    }
                }
            }
        }
    }
}