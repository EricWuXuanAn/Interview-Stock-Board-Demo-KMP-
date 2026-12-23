package com.wuxuanan.interviewstockboard.data

import com.wuxuanan.interviewstockboard.dataClasses.BwibbuData
import com.wuxuanan.interviewstockboard.dataClasses.StockAvgAllData
import com.wuxuanan.interviewstockboard.dataClasses.StockDayAllData
import de.jensklingenberg.ktorfit.Ktorfit
import de.jensklingenberg.ktorfit.http.GET
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json

interface StockApiService {
    @GET("exchangeReport/BWIBBU_ALL")
    suspend fun fetchExchangeReportAll(): List<BwibbuData>

    @GET("exchangeReport/STOCK_DAY_AVG_ALL")
    suspend fun fetchExchangeReportAvgAll(): List<StockAvgAllData>

    @GET("exchangeReport/STOCK_DAY_ALL")
    suspend fun fetchExchangeReportDayAll(): List<StockDayAllData>
}

val client = HttpClient { install(ContentNegotiation) { json() } }

val stockApiService =
    Ktorfit.Builder()
        .baseUrl("https://openapi.twse.com.tw/v1/")
        .httpClient(client)
        .build()
        .createStockApiService()

