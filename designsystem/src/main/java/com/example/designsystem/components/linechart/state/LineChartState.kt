package com.example.designsystem.components.linechart.state

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.linechart.config.LineChartConfig
import com.example.designsystem.components.linechart.models.LineChartPreset
import com.example.designsystem.components.linechart.models.LineChartSelection
import com.example.designsystem.components.linechart.models.LineChartSeries
import com.example.designsystem.components.linechart.models.LineChartStatus
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class LineChartState(
    val title: String? = null,
    val series: ImmutableList<LineChartSeries> = persistentListOf(),
    val presets: ImmutableList<LineChartPreset> = persistentListOf(),
    val selectedPresetId: String? = null,
    val status: LineChartStatus = LineChartStatus.Normal,
    val errorMessage: String? = null,
    val config: LineChartConfig = LineChartConfig(),
    val selection: LineChartSelection? = null,
) {
    val hasSeries: Boolean get() = series.isNotEmpty()
    val hasPresets: Boolean get() = presets.isNotEmpty()
    val isNormal: Boolean get() = status == LineChartStatus.Normal
    val isLoading: Boolean get() = status == LineChartStatus.Loading
    val isEmpty: Boolean get() = status == LineChartStatus.Empty
    val isError: Boolean get() = status == LineChartStatus.Error
    val shouldShowPresets: Boolean get() = hasPresets
    val shouldShowEmpty: Boolean get() = isEmpty || !hasSeries
    val shouldShowLegend: Boolean get() = isNormal && hasSeries && config.showLegend
}
