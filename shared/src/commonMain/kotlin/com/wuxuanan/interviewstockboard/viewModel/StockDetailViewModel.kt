package com.wuxuanan.interviewstockboard.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wuxuanan.interviewstockboard.data.StockRepository
import com.wuxuanan.interviewstockboard.ui.uiState.StockDetailUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StockDetailViewModel(
    private val stockRepository: StockRepository,
): ViewModel() {
    private val _uiState = MutableStateFlow(StockDetailUiState())
    val uiState = _uiState.asStateFlow()

    fun getStockDetail(code: String) {
        _uiState.value = _uiState.value.copy(isLoading = true)
        viewModelScope.launch {
            val result = stockRepository.getStockDetail(code)

            _uiState.update {
                it.copy(
                    isLoading = false,
                    stockDetail = result.stockDetail,
                    errorMessage = result.errorMessage
                )
            }
        }
    }
}
