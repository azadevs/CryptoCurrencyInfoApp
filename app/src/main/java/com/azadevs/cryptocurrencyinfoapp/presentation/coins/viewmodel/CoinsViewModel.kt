package com.azadevs.cryptocurrencyinfoapp.presentation.coins.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.azadevs.cryptocurrencyinfoapp.common.Resource
import com.azadevs.cryptocurrencyinfoapp.domain.use_case.get_coins.GetCoinsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Created by : Azamat Kalmurzaev
 * 14/11/25
 */
@HiltViewModel
class CoinsViewModel @Inject constructor(
    getCoinsUseCase: GetCoinsUseCase
) : ViewModel() {

    val state = getCoinsUseCase().map { resource ->
        when (resource) {
            is Resource.Error -> {
                CoinsState(error = resource.message ?: "An unexpected error occurred")
            }

            is Resource.Loading -> {
                CoinsState(isLoading = true)
            }

            is Resource.Success -> {
                CoinsState(coins = resource.data ?: emptyList())
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CoinsState())

}