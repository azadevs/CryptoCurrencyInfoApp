package com.azadevs.cryptocurrencyinfoapp.data.repository

import com.azadevs.cryptocurrencyinfoapp.data.remote.CoinApi
import com.azadevs.cryptocurrencyinfoapp.data.remote.model.toCoin
import com.azadevs.cryptocurrencyinfoapp.data.remote.model.toCoinDetails
import com.azadevs.cryptocurrencyinfoapp.domain.model.Coin
import com.azadevs.cryptocurrencyinfoapp.domain.model.CoinDetails
import com.azadevs.cryptocurrencyinfoapp.domain.repository.CoinRepository
import jakarta.inject.Inject

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
class ProdCoinRepository @Inject constructor(
    private val api: CoinApi
) : CoinRepository {

    override suspend fun getCoins(): List<Coin> {
        return api.getCoins().map { it.toCoin() }
    }

    override suspend fun getCoinById(coinId: String): CoinDetails {
        return api.getCoinById(coinId).toCoinDetails()
    }

}