package com.example.designsystem.components.linechart.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.components.linechart.intent.LineChartIntent
import com.example.designsystem.components.linechart.state.LineChartState
import com.example.designsystem.components.linechart.ui.subcomponents.LineChartCanvas
import com.example.designsystem.components.linechart.ui.subcomponents.LineChartLegendAndSelectionInfo
import com.example.designsystem.components.linechart.ui.subcomponents.LineChartPresets
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsText

private const val CHART_HEIGHT_DP = 260
private const val PADDING_CONTAINER_DP = 16
private const val SPACING_MEDIUM_DP = 8
private const val SPACING_LARGE_DP = 12

@Composable
fun LineChart(
    state: LineChartState,
    onIntent: (LineChartIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(PADDING_CONTAINER_DP.dp),
        verticalArrangement = Arrangement.spacedBy(SPACING_LARGE_DP.dp),
    ) {
        // Title
        state.title?.let { titleText ->
            DsText(
                text = titleText,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }

        // Preset Chips / Filters
        if (state.shouldShowPresets) {
            LineChartPresets(
                presets = state.presets,
                selectedPresetId = state.selectedPresetId,
                onIntent = onIntent,
            )
        }

        // Main Content Area based on Status
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(CHART_HEIGHT_DP.dp),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            tonalElevation = 2.dp,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(PADDING_CONTAINER_DP.dp),
                contentAlignment = Alignment.Center,
            ) {
                when {
                    state.isLoading -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(SPACING_MEDIUM_DP.dp),
                        ) {
                            CircularProgressIndicator()
                            DsText(
                                text = stringResource(R.string.ds_chart_loading),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    state.shouldShowEmpty -> {
                        DsText(
                            text = stringResource(R.string.ds_chart_empty),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    state.isError -> {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(SPACING_MEDIUM_DP.dp),
                        ) {
                            DsText(
                                text = state.errorMessage ?: stringResource(R.string.ds_chart_error),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error,
                            )
                            DsButton(onClick = { onIntent(LineChartIntent.Retry) }) {
                                DsText(text = stringResource(R.string.ds_chart_retry))
                            }
                        }
                    }
                    else -> {
                        LineChartCanvas(
                            state = state,
                            onIntent = onIntent,
                        )
                    }
                }
            }
        }

        // Legend / Selection Info summary
        if (state.shouldShowLegend) {
            LineChartLegendAndSelectionInfo(state = state)
        }
    }
}
