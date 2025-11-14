package com.azadevs.cryptocurrencyinfoapp.domain.use_case.get_coins

import com.azadevs.cryptocurrencyinfoapp.common.Resource
import com.azadevs.cryptocurrencyinfoapp.domain.model.Coin
import com.azadevs.cryptocurrencyinfoapp.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
class GetCoinsUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(): Flow<Resource<List<Coin>>> = flow {
        try {
            emit(Resource.Loading())
            val coins = repository.getCoins()
            emit(Resource.Success(coins))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (_: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection"))
        }
    }

}