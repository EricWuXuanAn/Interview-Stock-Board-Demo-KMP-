package com.wuxuanan.interviewstockboard.ui.core.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wuxuanan.interviewstockboard.ui.core.color_0F172A
import com.wuxuanan.interviewstockboard.ui.core.color_475569
import com.wuxuanan.interviewstockboard.ui.core.color_F8F5F1
import interviewstockboard.shared.generated.resources.Res
import interviewstockboard.shared.generated.resources.ic_arrow_back
import org.jetbrains.compose.resources.painterResource

@Composable
fun BaseAppTopBar(
    title: String = "",
    subtitle: String = "",
    isShowNavBack: Boolean = false,
    rightFunctionBtn: @Composable BoxScope.() -> Unit = {},
    onNavBack: () -> Unit = {},
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color_F8F5F1)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp)
                .padding(start = if (isShowNavBack) 4.dp else 16.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isShowNavBack) {
                IconButton(onClick = onNavBack) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_arrow_back),
                        contentDescription = "go back",
                        tint = color_0F172A,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Text(
                text = title,
                modifier = Modifier.weight(1f),
                fontSize = if (isShowNavBack) 20.sp else 28.sp,
                fontWeight = FontWeight.Bold,
                color = color_0F172A,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Box(contentAlignment = Alignment.Center) {
                rightFunctionBtn()
            }
        }

        if (subtitle.isNotBlank()) {
            Text(
                text = subtitle,
                modifier = Modifier.padding(
                    start = if (isShowNavBack) 52.dp else 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                ),
                fontSize = 14.sp,
                color = color_475569
            )
        }
    }
}
