package com.example.designsystem.components.linechart.models

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class LineChartSeries(
    val id: String,
    val name: String? = null,
    val color: Color? = null,
    val points: ImmutableList<LineChartPoint> = persistentListOf(),
    val style: LineChartSeriesStyle = LineChartSeriesStyle(),
)

@Immutable
data class LineChartPoint(
    val id: String? = null,
    val x: Float,
    val xLabel: String? = null,
    val y: Float?,
    val metadata: Map<String, Any?> = emptyMap(),
)

@Immutable
data class LineChartPreset(
    val id: String,
    val label: String,
)

@Immutable
data class LineChartSeriesStyle(
    val strokeWidthDp: Float = 2.5f,
    val markerSizeDp: Float = 6f,
    val showMarkers: Boolean = true,
    val showGradientFill: Boolean = false,
    val lineStyle: LineChartLineStyle = LineChartLineStyle.Solid,
)

enum class LineChartLineStyle {
    Solid,
    Dashed,
}

enum class LineChartStatus {
    Normal,
    Loading,
    Empty,
    Error,
}

@Immutable
data class LineChartSelection(
    val selectedX: Float,
    val seriesValues: ImmutableList<SelectedSeriesPoint>,
)

@Immutable
data class SelectedSeriesPoint(
    val seriesId: String,
    val seriesName: String?,
    val pointId: String?,
    val x: Float,
    val xLabel: String?,
    val y: Float?,
    val metadata: Map<String, Any?>,
)
