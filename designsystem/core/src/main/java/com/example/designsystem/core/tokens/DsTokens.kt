package com.example.designsystem.core.tokens

import androidx.annotation.ColorRes
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.designsystem.core.R

@Immutable
object DsColor {
    @ColorRes
    val shimmerBase: Int = R.color.ds_shimmer_base
    @ColorRes
    val shimmerHighlight: Int = R.color.ds_shimmer_highlight
}

@Immutable
object DsAnimation {
    val shimmerDurationMillis = 1000
}

@Immutable
object DsSpacing {
    val xxs: Dp = 4.dp
    val xs: Dp = 8.dp
    val sm: Dp = 12.dp
    val md: Dp = 16.dp
    val lg: Dp = 24.dp
    val xl: Dp = 32.dp
    val xxl: Dp = 48.dp
}

@Immutable
object DsShape {
    val none = RoundedCornerShape(0.dp)
    val small = RoundedCornerShape(4.dp)
    val medium = RoundedCornerShape(8.dp)
    val large = RoundedCornerShape(16.dp)
    val extraLarge = RoundedCornerShape(24.dp)
    val full = CircleShape
}

@Immutable
object DsElevation {
    val none: Dp = 0.dp
    val small: Dp = 1.dp
    val medium: Dp = 3.dp
    val large: Dp = 6.dp
    val extraLarge: Dp = 8.dp
}
