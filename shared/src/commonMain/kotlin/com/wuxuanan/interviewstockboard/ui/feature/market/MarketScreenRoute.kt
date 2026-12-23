package com.wuxuanan.interviewstockboard.ui.feature.market

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.wuxuanan.interviewstockboard.ui.uiState.MarketSortOption
import com.wuxuanan.interviewstockboard.viewModel.MarketViewModel

@Composable
fun MarketScreenRoute(
    viewModel: MarketViewModel,
    onStockClick: (String) -> Unit
){
    val uiState = viewModel.uiState.collectAsState()

    MarketScreen(
        uiState = uiState.value,
        onSortOptionClick = viewModel::showSortSheetVisibilityChange,
        onSortOptionSelected = { sortBy: MarketSortOption, isDescending: Boolean ->
            viewModel.setStockListSortedByDescending(isDescending)
            viewModel.filterStockBy(sortBy)
            viewModel.showSortSheetVisibilityChange()
        },
        onStockClick = onStockClick
    )
}
