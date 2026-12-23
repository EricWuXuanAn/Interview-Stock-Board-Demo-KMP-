package com.wuxuanan.interviewstockboard.ui.feature.stockDetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.wuxuanan.interviewstockboard.viewModel.StockDetailViewModel

@Composable
fun StockDetailScreenRoute(
    viewModel: StockDetailViewModel,
    code: String,
    onBackClick: () -> Unit,
) {
    LaunchedEffect(Unit) {
        viewModel.getStockDetail(code)
    }

    val uiState by viewModel.uiState.collectAsState()

    StockDetailScreen(
        uiState = uiState,
        onBackClick = onBackClick,
    )
}