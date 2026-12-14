package com.example.feature.chart.domain.model

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.linechart.models.LineChartPreset
import com.example.designsystem.components.linechart.models.LineChartSeries
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class ChartRawData(
    val title: String,
    val series: ImmutableList<LineChartSeries>,
    val presets: ImmutableList<LineChartPreset>,
)
