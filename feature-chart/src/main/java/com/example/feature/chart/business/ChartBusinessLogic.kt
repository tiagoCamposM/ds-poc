package com.example.feature.chart.business

import com.example.designsystem.components.linechart.models.LineChartSelection
import com.example.designsystem.components.linechart.models.LineChartSeries
import com.example.designsystem.components.linechart.models.SelectedSeriesPoint
import com.example.feature.chart.business.stub.ChartFeatureStubs
import com.example.feature.chart.presentation.state.ChartFeatureState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toPersistentList

class ChartBusinessLogic(
    private val stubs: ChartFeatureStubs = ChartFeatureStubs,
) {

    fun getInitialState(): ChartFeatureState {
        val initialState = stubs.createInitialState()
        val processedSeries = sortAndDeduplicateSeries(initialState.series)
        return initialState.copy(
            series = processedSeries,
            fullSeries = processedSeries,
        )
    }

    fun filterSeriesByPreset(fullSeries: ImmutableList<LineChartSeries>, presetId: String): ImmutableList<LineChartSeries> {
        return when (presetId) {
            "preset_five_points" -> {
                fullSeries.map { series ->
                    val lastFivePoints = series.points.takeLast(5).toPersistentList()
                    series.copy(points = lastFivePoints)
                }.toPersistentList()
            }
            else -> fullSeries
        }
    }

    fun sortAndDeduplicateSeries(seriesList: ImmutableList<LineChartSeries>): ImmutableList<LineChartSeries> {
        val processedSeriesList = seriesList.map { series ->
            val sortedPoints = series.points.sortedBy { point -> point.x }
            val deduplicatedPoints = sortedPoints.distinctBy { point -> Pair(point.x, point.y) }
            series.copy(points = deduplicatedPoints.toPersistentList())
        }
        return processedSeriesList.toPersistentList()
    }

    fun calculateSelection(seriesList: ImmutableList<LineChartSeries>, targetX: Float): LineChartSelection {
        val selectedPointsList = mutableListOf<SelectedSeriesPoint>()

        seriesList.forEach { series ->
            val matchingPoint = series.points.minByOrNull { point -> kotlin.math.abs(point.x - targetX) }
            if (matchingPoint != null) {
                selectedPointsList.add(
                    SelectedSeriesPoint(
                        seriesId = series.id,
                        seriesName = series.name,
                        pointId = matchingPoint.id,
                        x = matchingPoint.x,
                        xLabel = matchingPoint.xLabel,
                        y = matchingPoint.y,
                        metadata = matchingPoint.metadata,
                    )
                )
            }
        }

        return LineChartSelection(
            selectedX = targetX,
            seriesValues = selectedPointsList.toPersistentList(),
        )
    }
}
