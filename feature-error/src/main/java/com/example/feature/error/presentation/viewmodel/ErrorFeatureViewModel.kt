package com.example.feature.error.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature.error.presentation.intent.ErrorFeatureIntent
import com.example.feature.error.presentation.sideeffect.ErrorFeatureSideEffect
import com.example.feature.error.presentation.state.ErrorFeatureState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ErrorFeatureViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ErrorFeatureState())
    val uiState: StateFlow<ErrorFeatureState> = _uiState.asStateFlow()

    private val _sideEffect = Channel<ErrorFeatureSideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()

    fun onIntent(intent: ErrorFeatureIntent) {
        when (intent) {
            ErrorFeatureIntent.RetryClicked -> {
                viewModelScope.launch {
                    _sideEffect.send(ErrorFeatureSideEffect.ShowToast("Tentando reconectar..."))
                }
            }
        }
    }
}
