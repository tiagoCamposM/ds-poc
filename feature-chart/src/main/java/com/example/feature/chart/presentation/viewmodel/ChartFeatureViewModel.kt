package com.example.feature.chart.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.extensions.updateState
import com.example.designsystem.components.linechart.models.LineChartStatus
import com.example.feature.chart.business.ChartBusinessLogic
import com.example.feature.chart.presentation.intent.ChartFeatureIntent
import com.example.feature.chart.presentation.sideeffect.ChartFeatureSideEffect
import com.example.feature.chart.presentation.state.ChartFeatureState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class ChartFeatureViewModel(
    private val chartBusinessLogic: ChartBusinessLogic = ChartBusinessLogic(),
    private val stringProvider: ChartStringProvider,
) : ViewModel() {

    private val mutableUiState = MutableStateFlow(chartBusinessLogic.getInitialState())
    val uiState: StateFlow<ChartFeatureState> = mutableUiState.asStateFlow()

    private val mutableSideEffect = Channel<ChartFeatureSideEffect>(Channel.BUFFERED)
    val sideEffect = mutableSideEffect.receiveAsFlow()

    fun onIntent(intent: ChartFeatureIntent) {
        when (intent) {
            is ChartFeatureIntent.SelectPoint -> handleSelectPoint(intent.x)
            is ChartFeatureIntent.UpdateDragSelection -> handleUpdateDragSelection(intent.x)
            is ChartFeatureIntent.ClearSelection -> handleClearSelection()
            is ChartFeatureIntent.SelectPreset -> handleSelectPreset(intent.presetId)
            is ChartFeatureIntent.RetryLoading -> handleRetryLoading()
        }
    }

    private fun handleSelectPoint(targetX: Float) {
        val currentSeries = mutableUiState.value.series
        val newSelection = chartBusinessLogic.calculateSelection(currentSeries, targetX)

        mutableUiState.updateState { currentState ->
            currentState.copy(selection = newSelection)
        }
    }

    private fun handleUpdateDragSelection(targetX: Float) {
        handleSelectPoint(targetX)
    }

    private fun handleClearSelection() {
        mutableUiState.updateState { currentState ->
            currentState.copy(selection = null)
        }
    }

    private fun handleSelectPreset(presetId: String) {
        mutableUiState.updateState { currentState ->
            val updatedSeries = chartBusinessLogic.filterSeriesByPreset(currentState.fullSeries, presetId)
            currentState.copy(
                selectedPresetId = presetId,
                series = updatedSeries,
                selection = null,
            )
        }
        viewModelScope.launch {
            val message = stringProvider.getPresetSelectedMessage(presetId)
            mutableSideEffect.send(ChartFeatureSideEffect.ShowToast(message))
        }
    }

    private fun handleRetryLoading() {
        mutableUiState.updateState { currentState ->
            currentState.copy(status = LineChartStatus.Normal, errorMessage = null)
        }
    }
}
