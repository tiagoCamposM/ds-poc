package com.example.feature.chart.presentation.intent

sealed interface ChartFeatureIntent {
    data class SelectPoint(val seriesId: String, val pointId: String?, val x: Float) : ChartFeatureIntent
    data class UpdateDragSelection(val x: Float) : ChartFeatureIntent
    data object ClearSelection : ChartFeatureIntent
    data class SelectPreset(val presetId: String) : ChartFeatureIntent
    data object RetryLoading : ChartFeatureIntent
}
