package com.wuxuanan.interviewstockboard.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {
    @Serializable
    data object Start: Route
    @Serializable
    data object Market: Route

    @Serializable
    data class StockDetail(
        val code: String,
    ): Route
}
