package com.azadevs.cryptocurrencyinfoapp.presentation.coin_details.viewmodel

import com.azadevs.cryptocurrencyinfoapp.domain.model.CoinDetails

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
data class CoinDetailState(
    val isLoading: Boolean = false,
    val coin: CoinDetails? = null,
    val error: String = ""
)