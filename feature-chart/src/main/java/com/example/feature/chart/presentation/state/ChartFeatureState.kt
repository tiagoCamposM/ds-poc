package com.example.feature.chart.presentation.state

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.linechart.models.LineChartPreset
import com.example.designsystem.components.linechart.models.LineChartSelection
import com.example.designsystem.components.linechart.models.LineChartSeries
import com.example.designsystem.components.linechart.models.LineChartStatus
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class ChartFeatureState(
    val title: String = "Interactive Line Chart",
    val status: LineChartStatus = LineChartStatus.Normal,
    val errorMessage: String? = null,
    val series: ImmutableList<LineChartSeries> = persistentListOf(),
    val fullSeries: ImmutableList<LineChartSeries> = persistentListOf(),
    val presets: ImmutableList<LineChartPreset> = persistentListOf(),
    val selectedPresetId: String? = null,
    val selection: LineChartSelection? = null,
) {
    val isLoading: Boolean get() = status == LineChartStatus.Loading
    val isEmpty: Boolean get() = status == LineChartStatus.Empty
    val isError: Boolean get() = status == LineChartStatus.Error
    val isNormal: Boolean get() = status == LineChartStatus.Normal
    val hasValidSeries: Boolean get() = series.isNotEmpty()
    val shouldShowPresets: Boolean get() = presets.isNotEmpty()
}
