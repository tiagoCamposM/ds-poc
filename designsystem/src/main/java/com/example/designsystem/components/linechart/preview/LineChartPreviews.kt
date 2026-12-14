package com.example.designsystem.components.linechart.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.components.linechart.models.LineChartPoint
import com.example.designsystem.components.linechart.models.LineChartPreset
import com.example.designsystem.components.linechart.models.LineChartSeries
import com.example.designsystem.components.linechart.models.LineChartStatus
import com.example.designsystem.components.linechart.state.LineChartState
import com.example.designsystem.components.linechart.ui.LineChart
import kotlinx.collections.immutable.persistentListOf

@Preview(name = "Line Chart - Normal State", showBackground = true)
@Composable
fun LineChartNormalPreview() {
    val state = LineChartState(
        title = "Performance Evolution",
        presets = persistentListOf(
            LineChartPreset(id = "preset_five", label = "Last 5 Points"),
            LineChartPreset(id = "preset_all", label = "All Data"),
        ),
        selectedPresetId = "preset_five",
        status = LineChartStatus.Normal,
        series = persistentListOf(
            LineChartSeries(
                id = "series_a",
                name = "Series Alpha",
                points = persistentListOf(
                    LineChartPoint(x = 1f, y = 10f),
                    LineChartPoint(x = 2f, y = 25f),
                    LineChartPoint(x = 3f, y = 15f),
                    LineChartPoint(x = 4f, y = 30f),
                    LineChartPoint(x = 5f, y = 45f),
                )
            ),
            LineChartSeries(
                id = "series_b",
                name = "Series Beta",
                points = persistentListOf(
                    LineChartPoint(x = 1f, y = 5f),
                    LineChartPoint(x = 2f, y = 18f),
                    LineChartPoint(x = 3f, y = 22f),
                    LineChartPoint(x = 4f, y = 28f),
                    LineChartPoint(x = 5f, y = 40f),
                )
            )
        )
    )

    LineChart(
        state = state,
        onIntent = {},
    )
}

@Preview(name = "Line Chart - Loading State", showBackground = true)
@Composable
fun LineChartLoadingPreview() {
    val state = LineChartState(
        title = "Loading Chart",
        status = LineChartStatus.Loading,
    )

    LineChart(
        state = state,
        onIntent = {},
    )
}

@Preview(name = "Line Chart - Empty State", showBackground = true)
@Composable
fun LineChartEmptyPreview() {
    val state = LineChartState(
        title = "Empty Chart",
        status = LineChartStatus.Empty,
    )

    LineChart(
        state = state,
        onIntent = {},
    )
}

@Preview(name = "Line Chart - Error State", showBackground = true)
@Composable
fun LineChartErrorPreview() {
    val state = LineChartState(
        title = "Chart Error",
        status = LineChartStatus.Error,
        errorMessage = "Failed to load chart data from server.",
    )

    LineChart(
        state = state,
        onIntent = {},
    )
}
