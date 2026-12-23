package com.wuxuanan.interviewstockboard.utils

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.wuxuanan.interviewstockboard.data.StockRepository
import com.wuxuanan.interviewstockboard.viewModel.MarketViewModel
import com.wuxuanan.interviewstockboard.viewModel.StockDetailViewModel

object ViewModelFactory {
    @Composable
    fun getMarketViewModel(
        stockRepository: StockRepository,
    ): MarketViewModel {
        return viewModel(
            factory = viewModelFactory {
                initializer {
                    MarketViewModel(stockRepository)
                }
            }
        )
    }

    @Composable
    fun getStockDetailViewModel(
        stockRepository: StockRepository,
    ): StockDetailViewModel {
        return viewModel(
            factory = viewModelFactory {
                initializer {
                    StockDetailViewModel(stockRepository)
                }
            }
        )
    }
}