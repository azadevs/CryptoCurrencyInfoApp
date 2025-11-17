package com.azadevs.cryptocurrencyinfoapp.presentation.utils

import kotlinx.serialization.Serializable

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */

@Serializable
object CoinsScreenRoute

@Serializable
data class CoinDetailsScreenRoute(
    val coinId: String
)
