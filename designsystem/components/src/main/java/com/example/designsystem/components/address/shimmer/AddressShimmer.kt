package com.example.designsystem.components.address.shimmer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.designsystem.core.components.dsShimmer
import com.example.designsystem.core.tokens.DsShape
import com.example.designsystem.core.tokens.DsSpacing

private const val SHIMMER_BOX_HEIGHT_DP = 56
private const val SHIMMER_REPEAT_COUNT = 3

@Composable
fun AddressShimmerPlaceholder() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(DsSpacing.md)
    ) {
        repeat(SHIMMER_REPEAT_COUNT) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(SHIMMER_BOX_HEIGHT_DP.dp)
                    .clip(DsShape.medium)
                    .dsShimmer()
            )
        }
    }
}
