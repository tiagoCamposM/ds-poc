package com.example.designsystem.core.components

import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.IntSize
import com.example.designsystem.core.tokens.DsAnimation
import com.example.designsystem.core.tokens.DsColor

fun Modifier.dsShimmer(): Modifier = composed {
    var size by remember { mutableStateOf(IntSize.Zero) }
    val transition = rememberInfiniteTransition(label = "DsShimmer")
    val startOffsetX by transition.animateFloat(
        initialValue = -2f * size.width.toFloat(),
        targetValue = 2f * size.width.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(DsAnimation.shimmerDurationMillis)
        ),
        label = "ShimmerOffset"
    )

    val shimmerBaseColor = colorResource(id = DsColor.shimmerBase)
    val shimmerHighlightColor = colorResource(id = DsColor.shimmerHighlight)

    background(
        brush = Brush.linearGradient(
            colors = listOf(
                shimmerBaseColor,
                shimmerHighlightColor,
                shimmerBaseColor,
            ),
            start = Offset(startOffsetX, 0f),
            end = Offset(startOffsetX + size.width.toFloat(), size.height.toFloat())
        )
    ).onGloballyPositioned { size = it.size }
}
