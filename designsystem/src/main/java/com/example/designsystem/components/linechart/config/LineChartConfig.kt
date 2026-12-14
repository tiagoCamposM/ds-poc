package com.example.designsystem.components.linechart.config

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class LineChartConfig(
    val colorMode: LineChartColorMode = LineChartColorMode.ColorBySign,
    val positiveColor: Color = Color.Unspecified,
    val negativeColor: Color = Color.Unspecified,
    val zeroColor: Color = Color.Unspecified,
    val defaultSeriesColor: Color = Color.Unspecified,
    val missingValueStrategy: LineChartMissingValueStrategy = LineChartMissingValueStrategy.Gap,
    val showGrid: Boolean = true,
    val showAxes: Boolean = true,
    val showLegend: Boolean = true,
    val showCrosshairHorizontal: Boolean = false,
    val matchToleranceX: Float = 40f,
    val matchStrategy: LineChartMatchStrategy = LineChartMatchStrategy.Exact,
    val enableAnimations: Boolean = true,
)

enum class LineChartColorMode {
    Fixed,
    ColorBySign,
}

enum class LineChartMissingValueStrategy {
    Gap,
    Connect,
}

enum class LineChartMatchStrategy {
    Exact,
    Proximity,
}
