package com.azadevs.cryptocurrencyinfoapp.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.azadevs.cryptocurrencyinfoapp.presentation.coin_details.CoinDetailsScreen
import com.azadevs.cryptocurrencyinfoapp.presentation.coins.CoinsScreen
import com.azadevs.cryptocurrencyinfoapp.presentation.ui.theme.CryptoCurrencyInfoAppTheme
import com.azadevs.cryptocurrencyinfoapp.presentation.utils.CoinDetailsScreenRoute
import com.azadevs.cryptocurrencyinfoapp.presentation.utils.CoinsScreenRoute
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoCurrencyInfoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        color = MaterialTheme.colorScheme.background
                    ) {
                        val navController = rememberNavController()

                        NavHost(
                            navController,
                            startDestination = CoinsScreenRoute
                        ) {
                            composable<CoinsScreenRoute> {
                                CoinsScreen(navController)
                            }
                            composable<CoinDetailsScreenRoute> {
                                CoinDetailsScreen(navController = navController)
                            }
                        }
                    }
                }
            }
        }
    }
}

