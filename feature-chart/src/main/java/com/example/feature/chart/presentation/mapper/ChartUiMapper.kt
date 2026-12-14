package com.example.feature.chart.presentation.mapper

import androidx.compose.runtime.Composable
import com.example.designsystem.components.linechart.state.LineChartState as DsLineChartState
import com.example.feature.chart.presentation.state.ChartFeatureState

@Composable
fun ChartFeatureState.toDsLineChartState(): DsLineChartState {
    return DsLineChartState(
        title = title,
        series = series,
        presets = presets,
        selectedPresetId = selectedPresetId,
        status = status,
        errorMessage = errorMessage,
        selection = selection,
    )
}
