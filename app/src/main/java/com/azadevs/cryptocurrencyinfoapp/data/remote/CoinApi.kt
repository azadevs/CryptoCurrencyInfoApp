package com.azadevs.cryptocurrencyinfoapp.data.remote

import com.azadevs.cryptocurrencyinfoapp.data.remote.model.CoinDetailsResponse
import com.azadevs.cryptocurrencyinfoapp.data.remote.model.CoinResponse
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Created by : Azamat Kalmurzaev
 * 13/11/25
 */
interface CoinApi {

    @GET("/v1/coins/")
    suspend fun getCoins(): List<CoinResponse>

    @GET("/v1/coins/{coinId}/")
    suspend fun getCoinById(@Path("coinId") coinId: String): CoinDetailsResponse
}