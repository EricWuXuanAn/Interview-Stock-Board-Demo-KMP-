package com.wuxuanan.interviewstockboard.ui.feature.stockDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wuxuanan.interviewstockboard.ui.core.color_0F172A
import com.wuxuanan.interviewstockboard.ui.core.color_16803C
import com.wuxuanan.interviewstockboard.ui.core.color_1D4ED8
import com.wuxuanan.interviewstockboard.ui.core.color_475569
import com.wuxuanan.interviewstockboard.ui.core.color_D92D20
import com.wuxuanan.interviewstockboard.ui.core.color_E2E8F0
import com.wuxuanan.interviewstockboard.ui.core.color_EFF2FC
import com.wuxuanan.interviewstockboard.ui.core.color_F8F5F1
import com.wuxuanan.interviewstockboard.ui.core.color_FFFFFF
import com.wuxuanan.interviewstockboard.ui.core.component.BaseAppTopBar
import com.wuxuanan.interviewstockboard.ui.uiState.StockDetailUiState
import com.wuxuanan.interviewstockboard.utils.StockUtils
import interviewstockboard.shared.generated.resources.Res
import interviewstockboard.shared.generated.resources.str_closing_price
import interviewstockboard.shared.generated.resources.str_dividend_yield
import interviewstockboard.shared.generated.resources.str_highest_price
import interviewstockboard.shared.generated.resources.str_lowest_price
import interviewstockboard.shared.generated.resources.str_monthly_average_price
import interviewstockboard.shared.generated.resources.str_opening_price
import interviewstockboard.shared.generated.resources.str_pb_ratio
import interviewstockboard.shared.generated.resources.str_price_change
import interviewstockboard.shared.generated.resources.str_pr_ratio
import interviewstockboard.shared.generated.resources.str_traded_price
import interviewstockboard.shared.generated.resources.str_traded_volumn
import interviewstockboard.shared.generated.resources.str_transaction_count
import org.jetbrains.compose.resources.stringResource

@Composable
fun StockDetailScreen(
    uiState: StockDetailUiState,
    onBackClick: () -> Unit,
) {
    Scaffold(
        Modifier
            .fillMaxWidth()
            .background(color_F8F5F1)
            .safeDrawingPadding(),
        containerColor = color_F8F5F1,
        topBar = {
            BaseAppTopBar(
                title = "${uiState.stockDetail?.code ?: ""} ${uiState.stockDetail?.name ?: ""}",
                isShowNavBack = true,
                onNavBack = onBackClick,
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
            ){
                TopInfoRow(
                    closingPrice = uiState.stockDetail?.closingPrice,
                    priceChange = uiState.stockDetail?.priceChange,
                    changePrecent = uiState.stockDetail?.changePercent,
                    prRatio = uiState.stockDetail?.prRatio,
                    dividendYield = uiState.stockDetail?.dividendYield,
                    pbRatio = uiState.stockDetail?.pbRatio,
                )

                Spacer(
                    modifier = Modifier.fillMaxWidth().height(16.dp)
                )

                StockPriceInfoCard(
                    monthlyAveragePrice = uiState.stockDetail?.monthlyAveragePrice,
                    tradeVolume = uiState.stockDetail?.tradeVolume,
                    tradeValue = uiState.stockDetail?.tradeValue,
                    transactionCount = uiState.stockDetail?.transactionCount,
                    openingPrice = uiState.stockDetail?.openingPrice,
                    highestPrice = uiState.stockDetail?.highestPrice,
                    lowestPrice = uiState.stockDetail?.lowestPrice,
                )
            }

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = color_1D4ED8
                )
            }
        }
    }
}

@Composable
private fun StockPriceInfoCard(
    monthlyAveragePrice: Double?,
    tradeVolume: Long?,
    tradeValue: Long?,
    transactionCount: Long?,
    openingPrice: Double?,
    highestPrice: Double?,
    lowestPrice: Double?,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color_FFFFFF),
        border = BorderStroke(1.dp, color_E2E8F0)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = "股價與交易資訊",
                color = color_0F172A,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            StockDetailInfoRow(
                stringResource(Res.string.str_monthly_average_price),
                StockUtils.formatPrice(monthlyAveragePrice)
            )
            StockDetailInfoRow(
                stringResource(Res.string.str_traded_volumn),
                tradeVolume?.let(StockUtils::formatInteger) ?: "—"
            )
            StockDetailInfoRow(
                stringResource(Res.string.str_traded_price),
                tradeValue?.let(StockUtils::formatInteger) ?: "—"
            )
            StockDetailInfoRow(
                stringResource(Res.string.str_transaction_count),
                transactionCount?.let(StockUtils::formatInteger) ?: "—"
            )
            StockDetailInfoRow(
                stringResource(Res.string.str_opening_price),
                StockUtils.formatPrice(openingPrice)
            )
            StockDetailInfoRow(
                stringResource(Res.string.str_highest_price),
                StockUtils.formatPrice(highestPrice)
            )
            StockDetailInfoRow(
                stringResource(Res.string.str_lowest_price),
                StockUtils.formatPrice(lowestPrice),
                showDivider = false
            )
        }
    }
}

@Composable
private fun StockDetailInfoRow(
    label: String,
    value: String,
    showDivider: Boolean = true,
) {
    Row(
        modifier = Modifier.fillMaxWidth().height(40.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = color_0F172A,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            color = color_0F172A,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }

    if (showDivider) {
        HorizontalDivider(color = color_E2E8F0)
    }
}

@Composable
private fun TopInfoRow(
    closingPrice: Double?,
    priceChange: Double?,
    changePrecent: Double?,
    prRatio: Double?,
    dividendYield: Double?,
    pbRatio: Double?,
){
    val closePriceColor = when {
        priceChange == null -> color_475569
        priceChange > 0 -> color_D92D20
        priceChange < 0 -> color_16803C
        else -> color_475569
    }
    val priceChangeText = priceChange?.let { change ->
        val percentText = changePrecent?.let {
            " (${StockUtils.formatSignedPrice(it)}%)"
        } ?: ""
        StockUtils.formatSignedPrice(change) + percentText
    } ?: "—"

    Column(
        modifier = Modifier.fillMaxWidth(),
    ){
        Row(
            modifier = Modifier.fillMaxWidth(),
        ){
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center,
            ){
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start,
                    text = stringResource(Res.string.str_closing_price),
                    color = color_475569,
                    fontSize = 14.sp,
                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start,
                    fontWeight = FontWeight.Bold,
                    text = StockUtils.formatPrice(closingPrice),
                    color = closePriceColor,
                    fontSize = 32.sp,
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center,
            ){
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start,
                    text = stringResource(Res.string.str_price_change),
                    color = color_475569,
                    fontSize = 14.sp,
                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start,
                    fontWeight = FontWeight.Bold,
                    text = priceChangeText,
                    color = closePriceColor,
                    fontSize = 16.sp,
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ){
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = color_EFF2FC)
            ){
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = stringResource(Res.string.str_pr_ratio),
                    color = color_475569,
                    fontSize = 14.sp,
                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = StockUtils.formatPrice(prRatio),
                    color = color_0F172A,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                )

            }

            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = color_EFF2FC)
            ){
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = "${stringResource(Res.string.str_dividend_yield)}(%)",
                    color = color_475569,
                    fontSize = 14.sp,
                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = StockUtils.formatPrice(dividendYield),
                    color = color_0F172A,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = color_EFF2FC)
            ){
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = stringResource(Res.string.str_pb_ratio),
                    color = color_475569,
                    fontSize = 14.sp,
                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = StockUtils.formatPrice(pbRatio),
                    color = color_0F172A,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}
