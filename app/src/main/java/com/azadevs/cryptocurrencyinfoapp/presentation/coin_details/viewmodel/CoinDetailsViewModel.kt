package com.azadevs.cryptocurrencyinfoapp.presentation.coin_details.viewmodel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azadevs.cryptocurrencyinfoapp.common.Constants
import com.azadevs.cryptocurrencyinfoapp.common.Resource
import com.azadevs.cryptocurrencyinfoapp.domain.use_case.get_coin.GetCoinUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
@HiltViewModel
class CoinDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCase: GetCoinUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CoinDetailState())
    val state = _state.asStateFlow()

    init {
        savedStateHandle.get<String>(Constants.PARAM_COIN_ID)?.let {
            getCoinById(it)
            Log.d("CoinDetailsViewModel", ": $it")
        }
    }

    private fun getCoinById(coinId: String) {
        useCase(coinId).onEach { resource ->
            when (resource) {
                is Resource.Error -> _state.value =
                    CoinDetailState(error = resource.message ?: "An unexpected error occured")

                is Resource.Loading -> _state.value = CoinDetailState(isLoading = true)
                is Resource.Success<*> -> _state.value = CoinDetailState(coin = resource.data)
            }
        }.launchIn(viewModelScope)
    }
}