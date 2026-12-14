package com.example.feature.chart.presentation.ui

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.designsystem.components.linechart.intent.LineChartIntent as DsLineChartIntent
import com.example.designsystem.components.linechart.ui.LineChart
import com.example.designsystem.components.scaffold.StandardScreenScaffold
import com.example.feature.chart.presentation.intent.ChartFeatureIntent
import com.example.feature.chart.presentation.mapper.toDsLineChartState
import com.example.feature.chart.presentation.sideeffect.ChartFeatureSideEffect
import com.example.feature.chart.presentation.state.ChartFeatureState
import com.example.feature.chart.presentation.viewmodel.ChartFeatureViewModel

@Composable
fun ChartScreen(
    viewModel: ChartFeatureViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                is ChartFeatureSideEffect.ShowToast -> {
                    Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    ChartContent(
        uiState = uiState,
        onIntent = viewModel::onIntent,
        onBack = onBack,
        modifier = modifier,
    )
}

@Composable
fun ChartContent(
    uiState: ChartFeatureState,
    onIntent: (ChartFeatureIntent) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dsState = uiState.toDsLineChartState()

    StandardScreenScaffold(
        onBack = onBack,
        modifier = modifier,
    ) { innerPadding ->
        LineChart(
            state = dsState,
            onIntent = { dsIntent ->
                when (dsIntent) {
                    is DsLineChartIntent.SelectPoint -> onIntent(ChartFeatureIntent.SelectPoint(dsIntent.seriesId, dsIntent.pointId, dsIntent.x))
                    is DsLineChartIntent.UpdateDragSelection -> onIntent(ChartFeatureIntent.UpdateDragSelection(dsIntent.x))
                    is DsLineChartIntent.ClearSelection -> onIntent(ChartFeatureIntent.ClearSelection)
                    is DsLineChartIntent.SelectPreset -> onIntent(ChartFeatureIntent.SelectPreset(dsIntent.presetId))
                    is DsLineChartIntent.Retry -> onIntent(ChartFeatureIntent.RetryLoading)
                }
            },
            modifier = Modifier.padding(innerPadding),
        )
    }
}
