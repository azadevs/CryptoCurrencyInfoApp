package com.azadevs.cryptocurrencyinfoapp.domain.repository

import com.azadevs.cryptocurrencyinfoapp.domain.model.Coin
import com.azadevs.cryptocurrencyinfoapp.domain.model.CoinDetails

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
interface CoinRepository {

    suspend fun getCoins(): List<Coin>

    suspend fun getCoinById(coinId: String): CoinDetails

}