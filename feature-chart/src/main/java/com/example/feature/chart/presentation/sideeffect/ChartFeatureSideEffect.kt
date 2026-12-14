package com.example.feature.chart.presentation.sideeffect

sealed interface ChartFeatureSideEffect {
    data class ShowToast(val message: String) : ChartFeatureSideEffect
}
