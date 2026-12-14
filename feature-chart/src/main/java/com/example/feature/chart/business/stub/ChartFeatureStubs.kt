package com.example.feature.chart.business.stub

import androidx.compose.ui.graphics.Color
import com.example.designsystem.components.linechart.models.LineChartPoint
import com.example.designsystem.components.linechart.models.LineChartPreset
import com.example.designsystem.components.linechart.models.LineChartSeries
import com.example.designsystem.components.linechart.models.LineChartStatus
import com.example.feature.chart.presentation.state.ChartFeatureState
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlin.random.Random

private const val MIN_POINTS = 5
private const val MAX_POINTS = 12
private const val MIN_Y_VALUE = -100
private const val MAX_Y_VALUE = 100

private const val COLOR_ALPHA_SERIES_HEX = 0xFF2196F3
private const val COLOR_BETA_SERIES_HEX = 0xFF4CAF50

object ChartFeatureStubs {

    fun createInitialState(): ChartFeatureState {
        val pointCount = Random.nextInt(MIN_POINTS, MAX_POINTS + 1)

        val seriesAlphaPoints = (1..pointCount).map { index ->
            val randomY = Random.nextInt(MIN_Y_VALUE, MAX_Y_VALUE + 1).toFloat()
            LineChartPoint(
                id = "alpha_$index",
                x = index.toFloat(),
                xLabel = "P$index",
                y = randomY,
            )
        }.toPersistentList()

        val seriesBetaPoints = (1..pointCount).map { index ->
            val randomY = Random.nextInt(MIN_Y_VALUE, MAX_Y_VALUE + 1).toFloat()
            LineChartPoint(
                id = "beta_$index",
                x = index.toFloat(),
                xLabel = "P$index",
                y = randomY,
            )
        }.toPersistentList()

        val rawSeries = persistentListOf(
            LineChartSeries(
                id = "series_alpha",
                name = "Series Alpha",
                color = Color(COLOR_ALPHA_SERIES_HEX),
                points = seriesAlphaPoints,
            ),
            LineChartSeries(
                id = "series_beta",
                name = "Series Beta",
                color = Color(COLOR_BETA_SERIES_HEX),
                points = seriesBetaPoints,
            ),
        )

        val samplePresets = persistentListOf(
            LineChartPreset(id = "preset_five_points", label = "Last 5 Points"),
            LineChartPreset(id = "preset_all_data", label = "All Data ($pointCount Points)"),
        )

        return ChartFeatureState(
            title = "Performance Metrics Comparison",
            status = LineChartStatus.Normal,
            series = rawSeries,
            presets = samplePresets,
            selectedPresetId = "preset_all_data",
        )
    }
}
