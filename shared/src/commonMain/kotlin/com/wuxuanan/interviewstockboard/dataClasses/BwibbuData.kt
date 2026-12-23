@file:Suppress("SpellCheckingInspection")

package com.wuxuanan.interviewstockboard.dataClasses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BwibbuData(
    @SerialName("Date")
    val date: String,
    @SerialName("Code")
    val code: String,
    @SerialName("Name")
    val name: String,
    // 本益比
    @SerialName("PEratio")
    val prRatio: String,
    // 殖利率
    @SerialName("DividendYield")
    val dividendYield: String,
    // 股價淨值比
    @SerialName("PBratio")
    val pbRatio: String,
)
