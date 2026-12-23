package com.wuxuanan.interviewstockboard.dataClasses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StockAvgAllData(
    @SerialName("Date")
    val date: String,
    @SerialName("Code")
    val code: String,
    @SerialName("Name")
    val name: String,
    @SerialName("ClosingPrice")
    val closingPrice: String,
    @SerialName("MonthlyAveragePrice")
    val monthlyAveragePrice: String
)
