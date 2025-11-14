package com.azadevs.cryptocurrencyinfoapp.domain.use_case.get_coin

import com.azadevs.cryptocurrencyinfoapp.common.Resource
import com.azadevs.cryptocurrencyinfoapp.domain.model.CoinDetails
import com.azadevs.cryptocurrencyinfoapp.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
class GetCoinUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(id: String): Flow<Resource<CoinDetails>> = flow {
        try {
            emit(Resource.Loading())
            val coinDetails = repository.getCoinById(id)
            emit(Resource.Success(coinDetails))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (_: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection"))
        }
    }
}