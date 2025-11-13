package com.azadevs.cryptocurrencyinfoapp.domain.model

/**
 * Created by : Azamat Kalmurzaev
 * 13/11/25
 */
data class Coin(
    val id: String,
    val isActive: Boolean,
    val name: String,
    val rank: Int,
    val symbol: String,
    val isNew: Boolean
)
