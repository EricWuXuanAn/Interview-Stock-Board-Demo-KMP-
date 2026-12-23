package com.wuxuanan.interviewstockboard.ui.dialog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wuxuanan.interviewstockboard.ui.core.color_0F172A
import com.wuxuanan.interviewstockboard.ui.core.color_1D4ED8
import com.wuxuanan.interviewstockboard.ui.core.color_475569
import com.wuxuanan.interviewstockboard.ui.core.color_E2E8F0
import com.wuxuanan.interviewstockboard.ui.core.color_FFFFFF
import com.wuxuanan.interviewstockboard.ui.uiState.MarketSortOption
import interviewstockboard.shared.generated.resources.Res
import interviewstockboard.shared.generated.resources.stock_option_change_price
import interviewstockboard.shared.generated.resources.stock_option_closing_price
import interviewstockboard.shared.generated.resources.stock_option_descending_default
import interviewstockboard.shared.generated.resources.stock_option_monthly_average_price
import interviewstockboard.shared.generated.resources.stock_option_sheet_title
import interviewstockboard.shared.generated.resources.stock_option_stock_code
import interviewstockboard.shared.generated.resources.stock_option_traded_value
import interviewstockboard.shared.generated.resources.stock_option_traded_volumn
import interviewstockboard.shared.generated.resources.stock_option_transaction_count
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockOptionBottomSheet(
    list: List<MarketSortOption>,
    selectedOption: MarketSortOption,
    isDescending: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (MarketSortOption, Boolean) -> Unit,
) {
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(
            SheetValue.Hidden,
            SheetValue.Expanded
        )
    )
    var selected by remember(selectedOption) { mutableStateOf(selectedOption) }
    var descending by remember(isDescending) { mutableStateOf(isDescending) }

    ModalBottomSheet(
        sheetState = sheetState,
        sheetGesturesEnabled = false,
        onDismissRequest = onDismiss,
        dragHandle = null,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        containerColor = color_FFFFFF
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth()
        ) {
            val sheetHeight = maxHeight * if (maxHeight < 480.dp) 0.7f else 0.5f

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(sheetHeight)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Text(
                    text = stringResource(Res.string.stock_option_sheet_title),
                    color = color_0F172A,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(list) { option ->
                        StockOptionItem(
                            option = option,
                            selected = selected == option,
                            onClick = { selected = option }
                        )
                        HorizontalDivider(color = color_E2E8F0)
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .clickable { descending = !descending },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = descending,
                        onCheckedChange = { descending = it },
                        colors = CheckboxDefaults.colors(checkedColor = color_1D4ED8)
                    )
                    Text(
                        text = stringResource(Res.string.stock_option_descending_default),
                        color = color_0F172A,
                        fontSize = 14.sp
                    )
                }

                Button(
                    onClick = { onConfirm(selected, descending) },
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 16.dp)
                        .heightIn(min = 48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = color_1D4ED8)
                ) {
                    Text(
                        "確定",
                        color = color_FFFFFF,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun StockOptionItem(
    option: MarketSortOption,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val headingText = when (option) {
        MarketSortOption.STOCK_CODE -> Res.string.stock_option_stock_code
        MarketSortOption.CLOSING_PRICE -> Res.string.stock_option_closing_price
        MarketSortOption.MONTHLY_AVERAGE_PRICE -> Res.string.stock_option_monthly_average_price
        MarketSortOption.PRICE_CHANGE -> Res.string.stock_option_change_price
        MarketSortOption.TRADE_VOLUME -> Res.string.stock_option_traded_volumn
        MarketSortOption.TRADE_VALUE -> Res.string.stock_option_traded_value
        MarketSortOption.TRANSACTION_COUNT -> Res.string.stock_option_transaction_count
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(onClick = onClick)
            .padding(start = 4.dp, end = 0.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(headingText),
            modifier = Modifier.weight(1f),
            color = color_0F172A,
            fontSize = 16.sp
        )

        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = color_1D4ED8,
                unselectedColor = color_475569
            )
        )
    }
}
