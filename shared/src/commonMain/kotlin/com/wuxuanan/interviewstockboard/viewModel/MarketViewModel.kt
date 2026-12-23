package com.wuxuanan.interviewstockboard.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wuxuanan.interviewstockboard.data.StockRepository
import com.wuxuanan.interviewstockboard.ui.uiState.MarketSortOption
import com.wuxuanan.interviewstockboard.ui.uiState.MarketUiState
import com.wuxuanan.interviewstockboard.ui.uiState.StockUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MarketViewModel(
    private val stockRepository: StockRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MarketUiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchMarketStockInfo()
    }

    private fun fetchMarketStockInfo() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            try {
                val stockList = stockRepository.getMarketStockInfo()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        stockList = sortStocks(stockList, it.sortBy, it.isDescending)
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message
                    )
                }
            }
        }
    }

    fun showSortSheetVisibilityChange(visible: Boolean? = null) {
        _uiState.update {
            it.copy(
                isSortSheetVisible = visible ?: !it.isSortSheetVisible
            )
        }
    }

    fun setStockListSortedByDescending(isDescending: Boolean) {
        _uiState.update {
            it.copy(
                isDescending = isDescending
            )
        }
    }

    fun filterStockBy(sortBy: MarketSortOption) {
        _uiState.update { state ->
            state.copy(
                sortBy = sortBy,
                stockList = sortStocks(state.stockList, sortBy, state.isDescending)
            )
        }
    }

    private fun sortStocks(
        stocks: List<StockUiState>,
        sortBy: MarketSortOption,
        isDescending: Boolean,
    ): List<StockUiState> {
        val sortedStocks = when (sortBy) {
            MarketSortOption.STOCK_CODE -> if (isDescending) {
                stocks.sortedByDescending { it.code }
            } else {
                stocks.sortedBy { it.code }
            }
            MarketSortOption.CLOSING_PRICE -> if (isDescending) {
                stocks.sortedByDescending { it.closingPrice }
            } else {
                stocks.sortedBy { it.closingPrice }
            }
            MarketSortOption.MONTHLY_AVERAGE_PRICE -> if (isDescending) {
                stocks.sortedByDescending { it.monthlyAveragePrice }
            } else {
                stocks.sortedBy { it.monthlyAveragePrice }
            }
            MarketSortOption.PRICE_CHANGE -> if (isDescending) {
                stocks.sortedByDescending { it.priceChange }
            } else {
                stocks.sortedBy { it.priceChange }
            }
            MarketSortOption.TRADE_VOLUME -> if (isDescending) {
                stocks.sortedByDescending { it.tradeVolume }
            } else {
                stocks.sortedBy { it.tradeVolume }
            }
            MarketSortOption.TRADE_VALUE -> if (isDescending) {
                stocks.sortedByDescending { it.tradeValue }
            } else {
                stocks.sortedBy { it.tradeValue }
            }
            MarketSortOption.TRANSACTION_COUNT -> if (isDescending) {
                stocks.sortedByDescending { it.transactionCount }
            } else {
                stocks.sortedBy { it.transactionCount }
            }
        }

        // 最後處理沒有值的選項排序到最後
        return when (sortBy) {
            MarketSortOption.STOCK_CODE -> sortedStocks
            MarketSortOption.CLOSING_PRICE -> sortedStocks.sortedBy { it.closingPrice == null }
            MarketSortOption.MONTHLY_AVERAGE_PRICE -> sortedStocks.sortedBy { it.monthlyAveragePrice == null }
            MarketSortOption.PRICE_CHANGE -> sortedStocks.sortedBy { it.priceChange == null }
            MarketSortOption.TRADE_VOLUME -> sortedStocks.sortedBy { it.tradeVolume == null }
            MarketSortOption.TRADE_VALUE -> sortedStocks.sortedBy { it.tradeValue == null }
            MarketSortOption.TRANSACTION_COUNT -> sortedStocks.sortedBy { it.transactionCount == null }
        }
    }
}
