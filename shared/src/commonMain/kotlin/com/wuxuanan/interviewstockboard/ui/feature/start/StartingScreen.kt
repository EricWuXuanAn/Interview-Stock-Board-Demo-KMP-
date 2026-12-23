package com.wuxuanan.interviewstockboard.ui.feature.start

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wuxuanan.interviewstockboard.ui.core.color_0F172A
import com.wuxuanan.interviewstockboard.ui.core.color_1D4ED8
import com.wuxuanan.interviewstockboard.ui.core.color_F8F5F1
import com.wuxuanan.interviewstockboard.ui.core.color_FFFFFF
import interviewstockboard.shared.generated.resources.Res
import interviewstockboard.shared.generated.resources.ic_arrow_forward
import interviewstockboard.shared.generated.resources.ic_stock_logo
import interviewstockboard.shared.generated.resources.start_background
import org.jetbrains.compose.resources.painterResource

@Composable
fun StartingScreen(onEnterMarket: () -> Unit) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(color_F8F5F1)
            .safeDrawingPadding()
    ) {
        val availableHeight = maxHeight

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .heightIn(min = availableHeight)
                .padding(
                    top = (availableHeight * 0.17f).coerceIn(24.dp, 144.dp),
                    bottom = 44.dp
                )
        ) {
            WelcomeText()

            Spacer(Modifier.height(24.dp))

            Image(
                painter = painterResource(Res.drawable.start_background),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 240.dp)
                    .aspectRatio(2f)
            )

            Spacer(Modifier.height(32.dp))
            Spacer(Modifier.weight(1f))

            Button(
                onClick = onEnterMarket,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp)
                    .heightIn(min = 56.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = color_1D4ED8,
                    contentColor = color_FFFFFF
                )
            ) {
                Text(text = "進入行情", fontSize = 16.sp)
                Icon(
                    painter = painterResource(Res.drawable.ic_arrow_forward),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun WelcomeText() {
    Column(
        modifier = Modifier.padding(horizontal = 32.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(Res.drawable.ic_stock_logo),
                contentDescription = null,
                modifier = Modifier.size(48.dp)
            )
            Text(
                text = "台股觀測",
                color = color_0F172A,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "掌握台股行情・洞察市場脈動",
            color = color_0F172A,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = "即時瀏覽上市個股價格與成交資訊，提供完整的股價、交易與估值數據，協助你更有效率地觀察台股。",
            color = color_0F172A,
            fontSize = 16.sp,
            lineHeight = 26.sp
        )
    }
}

@Preview
@Composable
private fun StartingScreenPreview() {
    StartingScreen(onEnterMarket = {})
}
