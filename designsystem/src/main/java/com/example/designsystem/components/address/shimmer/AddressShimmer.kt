package com.example.designsystem.components.address.shimmer

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

private const val SHIMMER_ANIMATION_DURATION_MILLIS = 1000
private const val SHIMMER_TARGET_VALUE = 1000f
private const val SHIMMER_CORNER_RADIUS_DP = 8
private const val SHIMMER_BOX_HEIGHT_DP = 56
private const val SHIMMER_SPACING_DP = 16
private const val SHIMMER_REPEAT_COUNT = 3
private const val SURFACE_VARIANT_ALPHA_HIGH = 0.6f
private const val SURFACE_VARIANT_ALPHA_LOW = 0.2f

@Composable
fun AddressShimmerPlaceholder() {
    val shimmerBrush = rememberShimmerBrush()
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SHIMMER_SPACING_DP.dp)
    ) {
        repeat(SHIMMER_REPEAT_COUNT) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(SHIMMER_BOX_HEIGHT_DP.dp)
                    .clip(RoundedCornerShape(SHIMMER_CORNER_RADIUS_DP.dp))
                    .background(shimmerBrush)
            )
        }
    }
}

@Composable
fun rememberShimmerBrush(): Brush {
    val transition = rememberInfiniteTransition(label = "shimmer_transition")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = SHIMMER_TARGET_VALUE,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = SHIMMER_ANIMATION_DURATION_MILLIS, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_anim"
    )
    val shimmerColors = listOf(
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = SURFACE_VARIANT_ALPHA_HIGH),
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = SURFACE_VARIANT_ALPHA_LOW),
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = SURFACE_VARIANT_ALPHA_HIGH),
    )
    return Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(translateAnim.value, translateAnim.value)
    )
}
