package com.azadevs.cryptocurrencyinfoapp.di

import com.azadevs.cryptocurrencyinfoapp.common.Constants.BASE_URL
import com.azadevs.cryptocurrencyinfoapp.data.remote.CoinApi
import com.azadevs.cryptocurrencyinfoapp.data.repository.ProdCoinRepository
import com.azadevs.cryptocurrencyinfoapp.domain.repository.CoinRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideCoinApiService(): CoinApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCoinApiRepository(api: CoinApi): CoinRepository {
        return ProdCoinRepository(api)
    }
}