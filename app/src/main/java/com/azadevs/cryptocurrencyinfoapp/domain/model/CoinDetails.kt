package com.azadevs.cryptocurrencyinfoapp.domain.model

import com.azadevs.cryptocurrencyinfoapp.data.remote.model.TeamMember

/**
 * Created by : Azamat Kalmurzaev
 * 13/11/25
 */
data class CoinDetails(
    val coinId: String,
    val name: String,
    val description: String,
    val symbol: String,
    val rank: Int,
    val isActive: Boolean,
    val tags: List<String>,
    val team: List<TeamMember>,
    val logo: String
)
