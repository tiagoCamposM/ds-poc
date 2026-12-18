package com.example.designsystem.components.linechart.ui.subcomponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.components.linechart.state.LineChartState
import com.example.designsystem.core.components.DsText

private const val SPACING_SMALL_DP = 4
private const val SPACING_MEDIUM_DP = 8
private const val SPACING_XLARGE_DP = 16
private const val LEGEND_INDICATOR_SIZE_DP = 12

@Composable
internal fun LineChartLegendAndSelectionInfo(
    state: LineChartState,
    modifier: Modifier = Modifier,
) {
    val defaultSeriesColor = state.config.defaultSeriesColor.takeOrElse { MaterialTheme.colorScheme.primary }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SPACING_SMALL_DP.dp),
    ) {
        if (state.config.showLegend) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SPACING_XLARGE_DP.dp),
            ) {
                state.series.forEach { series ->
                    val seriesColor = series.color?.takeIf { it != Color.Unspecified } ?: defaultSeriesColor
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(SPACING_SMALL_DP.dp),
                    ) {
                        Surface(
                            modifier = Modifier
                                .height(LEGEND_INDICATOR_SIZE_DP.dp)
                                .width(LEGEND_INDICATOR_SIZE_DP.dp),
                            shape = MaterialTheme.shapes.small,
                            color = seriesColor,
                        ) {}
                        DsText(
                            text = series.name ?: series.id,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        state.selection?.let { selection ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceVariant,
            ) {
                Column(
                    modifier = Modifier.padding(SPACING_MEDIUM_DP.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.ds_chart_position_x, selection.selectedX),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    selection.seriesValues.forEach { seriesPoint ->
                        val yText = seriesPoint.y?.toString() ?: "N/A"
                        val seriesDisplayName = seriesPoint.seriesName ?: seriesPoint.seriesId
                        DsText(
                            text = stringResource(R.string.ds_chart_series_y, seriesDisplayName, yText),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }
        }
    }
}
