package com.azadevs.cryptocurrencyinfoapp.presentation.coins.viewmodel

import com.azadevs.cryptocurrencyinfoapp.domain.model.Coin

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
data class CoinsState(
    val isLoading: Boolean = false,
    val coins: List<Coin> = emptyList(),
    val error: String = ""
)
