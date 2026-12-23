package com.wuxuanan.interviewstockboard.ui.feature.market

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.progressBarRangeInfo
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
import com.wuxuanan.interviewstockboard.ui.core.color_F8F5F1
import com.wuxuanan.interviewstockboard.ui.core.color_FFFFFF
import com.wuxuanan.interviewstockboard.ui.core.component.BaseAppTopBar
import com.wuxuanan.interviewstockboard.ui.dialog.StockOptionBottomSheet
import com.wuxuanan.interviewstockboard.ui.uiState.MarketSortOption
import com.wuxuanan.interviewstockboard.ui.uiState.MarketUiState
import com.wuxuanan.interviewstockboard.ui.uiState.StockUiState
import com.wuxuanan.interviewstockboard.utils.StockUtils.formatInteger
import com.wuxuanan.interviewstockboard.utils.StockUtils.formatPrice
import com.wuxuanan.interviewstockboard.utils.StockUtils.formatSignedPrice
import interviewstockboard.shared.generated.resources.Res
import interviewstockboard.shared.generated.resources.ic_chevron_right
import interviewstockboard.shared.generated.resources.ic_filter_sort
import interviewstockboard.shared.generated.resources.market_top_bar_subtitle
import interviewstockboard.shared.generated.resources.market_top_bar_title
import interviewstockboard.shared.generated.resources.str_closing_price
import interviewstockboard.shared.generated.resources.str_highest_price
import interviewstockboard.shared.generated.resources.str_lowest_price
import interviewstockboard.shared.generated.resources.str_monthly_average_price
import interviewstockboard.shared.generated.resources.str_opening_price
import interviewstockboard.shared.generated.resources.str_price_change
import interviewstockboard.shared.generated.resources.str_traded_price
import interviewstockboard.shared.generated.resources.str_traded_volumn
import interviewstockboard.shared.generated.resources.str_transaction_count
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun MarketScreen(
    uiState: MarketUiState,
    onSortOptionClick: (Boolean?) -> Unit,
    onSortOptionSelected: (MarketSortOption, Boolean) -> Unit,
    onStockClick: (String) -> Unit,
) {
    Scaffold(
        Modifier
            .fillMaxWidth()
            .background(color_F8F5F1)
            .safeDrawingPadding(),
        containerColor = color_F8F5F1,
        topBar = {
            BaseAppTopBar(
                title = stringResource(Res.string.market_top_bar_title),
                subtitle = stringResource(Res.string.market_top_bar_subtitle),
                isShowNavBack = false,
                rightFunctionBtn = {
                    Icon(
                        modifier = Modifier.clickable(
                            onClick = {
                                onSortOptionClick(null)
                            }
                        ),
                        painter = painterResource(Res.drawable.ic_filter_sort),
                        contentDescription = "sort"
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = rememberLazyListState(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 16.dp
                )
            ) {
                items(uiState.stockList.size) { index ->
                    StockCard(
                        stockUiState = uiState.stockList[index],
                        onClick = { code ->
                            onStockClick(code)
                        }
                    )
                }
            }

            if (uiState.isLoading) {
                val transition = rememberInfiniteTransition(label = "market_loading")
                val rotation by transition.animateFloat(
                    initialValue = 0f,
                    targetValue = 360f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(durationMillis = 900, easing = LinearEasing)
                    ),
                    label = "market_loading_rotation"
                )

                CircularProgressIndicator(
                    progress = { 0.25f },
                    modifier = Modifier
                        .align(Alignment.Center)
                        .graphicsLayer { rotationZ = rotation }
                        .clearAndSetSemantics {
                            progressBarRangeInfo = ProgressBarRangeInfo.Indeterminate
                        },
                    color = color_1D4ED8,
                    trackColor = Color.Transparent,
                    strokeCap = StrokeCap.Round
                )
            }
        }
    }

    if (uiState.isSortSheetVisible) {
        StockOptionBottomSheet(
            list = MarketSortOption.entries,
            selectedOption = uiState.sortBy,
            isDescending = uiState.isDescending,
            onDismiss = { onSortOptionClick(false) },
            onConfirm = onSortOptionSelected
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun StockCard(
    stockUiState: StockUiState,
    onClick: (String) -> Unit,
) {
    val closePriceColor = when {
        stockUiState.priceChange == null -> color_475569
        stockUiState.priceChange > 0 -> color_D92D20
        stockUiState.priceChange < 0 -> color_16803C
        else -> color_475569
    }

    Card(
        modifier = Modifier.fillMaxWidth()
            .padding(8.dp)
            .clickable(
                onClick = {
                    onClick(stockUiState.code)
                }
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color_FFFFFF),
        border = BorderStroke(1.dp, color_E2E8F0)
    ) {
        CardTopTitleRow(
            code = stockUiState.code,
            name = stockUiState.name
        )

        Spacer(
            modifier = Modifier.fillMaxWidth().height(10.dp)
        )

        CardMainInfoRow(
            closePriceColor = closePriceColor,
            closingPrice = stockUiState.closingPrice,
            monthlyAveragePrice = stockUiState.monthlyAveragePrice,
            priceChange = stockUiState.priceChange,
            changePercent = stockUiState.changePercent
        )

        Spacer(
            modifier = Modifier.fillMaxWidth().height(5.dp)
        )

        HorizontalDivider(modifier = Modifier.padding(horizontal = 8.dp), color = color_E2E8F0)

        CardBottomInfoRow(
            tradeVolume = stockUiState.tradeVolume,
            tradeValue = stockUiState.tradeValue,
            transactionCount = stockUiState.transactionCount,
            openingPrice = stockUiState.openingPrice,
            highestPrice = stockUiState.highestPrice,
            lowestPrice = stockUiState.lowestPrice
        )
    }

}


@Composable
private fun CardTopTitleRow(
    code: String,
    name: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = code,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = color_0F172A
        )
        Text(
            text = name,
            modifier = Modifier.weight(1f).padding(start = 8.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = color_0F172A,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Icon(
            painter = painterResource(Res.drawable.ic_chevron_right),
            contentDescription = null,
            tint = color_0F172A
        )
    }
}

@Composable
private fun CardMainInfoRow(
    closePriceColor: Color,
    closingPrice: Double?,
    monthlyAveragePrice: Double?,
    priceChange: Double?,
    changePercent: Double?,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                modifier = Modifier.padding(start = 8.dp),
                text = stringResource(Res.string.str_closing_price),
                fontSize = 14.sp,
                color = color_475569
            )
            Text(
                text = formatPrice(closingPrice),
                color = closePriceColor,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(Res.string.str_monthly_average_price),
                    fontSize = 14.sp,
                    color = color_475569,
                    modifier = Modifier.padding(start = 8.dp)
                )

                Text(
                    text = formatPrice(monthlyAveragePrice),
                    color = color_0F172A,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    modifier = Modifier.padding(start = 8.dp),
                    text = stringResource(Res.string.str_price_change),
                    fontSize = 14.sp,
                    color = color_475569
                )

                Text(
                    text = if (priceChange == null) "—" else {
                        val change = formatSignedPrice(priceChange)
                        val percent = changePercent?.let { " (${formatSignedPrice(it)}%)" } ?: ""
                        change + percent
                    },
                    color = closePriceColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun CardBottomInfoRow(
    tradeVolume: Long?,
    tradeValue: Long?,
    transactionCount: Long?,
    openingPrice: Double?,
    highestPrice: Double?,
    lowestPrice: Double?,
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        CardBottomInfoLine(
            stringResource(Res.string.str_traded_volumn),
            tradeVolume?.let(::formatInteger),
            stringResource(Res.string.str_opening_price),
            formatPrice(openingPrice)
        )
        CardBottomInfoLine(
            stringResource(Res.string.str_traded_price),
            tradeValue?.let(::formatInteger),
            stringResource(Res.string.str_highest_price),
            formatPrice(highestPrice)
        )
        CardBottomInfoLine(
            stringResource(Res.string.str_transaction_count),
            transactionCount?.let(::formatInteger),
            stringResource(Res.string.str_lowest_price),
            formatPrice(lowestPrice)
        )
    }
}

@Composable
private fun CardBottomInfoLine(
    leftLabel: String,
    leftValue: String?,
    rightLabel: String,
    rightValue: String?,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CardBottomInfoItem(leftLabel, leftValue, Modifier.weight(1.3f))
        CardBottomInfoItem(rightLabel, rightValue, Modifier.weight(1f))
    }
}

@Composable
private fun CardBottomInfoItem(label: String, value: String?, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(text = label, color = color_475569, fontSize = 12.sp, maxLines = 1)
        Text(
            text = value ?: "—",
            modifier = Modifier.weight(1f).padding(start = 4.dp),
            color = color_0F172A,
            fontSize = 12.sp,
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
