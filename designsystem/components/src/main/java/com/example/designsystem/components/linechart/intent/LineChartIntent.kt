package com.example.designsystem.components.linechart.intent

sealed interface LineChartIntent {
    data class SelectPoint(val seriesId: String, val pointId: String?, val x: Float) : LineChartIntent
    data class UpdateDragSelection(val x: Float) : LineChartIntent
    data object ClearSelection : LineChartIntent
    data class SelectPreset(val presetId: String) : LineChartIntent
    data object Retry : LineChartIntent
}
