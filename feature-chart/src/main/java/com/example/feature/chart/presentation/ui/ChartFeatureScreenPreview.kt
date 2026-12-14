package com.example.feature.chart.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.feature.chart.presentation.state.ChartFeatureState

@Preview(name = "Chart Screen Preview", showBackground = true)
@Composable
fun ChartScreenPreview() {
    ChartContent(
        uiState = ChartFeatureState(),
        onIntent = {},
        onBack = {},
    )
}
