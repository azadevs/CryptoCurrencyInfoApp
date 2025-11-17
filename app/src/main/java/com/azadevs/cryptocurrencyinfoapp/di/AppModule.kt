package com.azadevs.cryptocurrencyinfoapp.di

import com.azadevs.cryptocurrencyinfoapp.common.Constants.BASE_URL
import com.azadevs.cryptocurrencyinfoapp.data.remote.CoinApi
import com.azadevs.cryptocurrencyinfoapp.data.repository.ProdCoinRepository
import com.azadevs.cryptocurrencyinfoapp.domain.repository.CoinRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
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
    fun provideHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            ).build()
    }

    @Provides
    @Singleton
    fun provideCoinApiService(httpClient: OkHttpClient): CoinApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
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