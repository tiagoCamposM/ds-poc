package com.example.feature.bottomsheet.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.extensions.updateState
import com.example.feature.bottomsheet.presentation.intent.BottomSheetFeatureIntent
import com.example.feature.bottomsheet.presentation.sideeffect.BottomSheetFeatureSideEffect
import com.example.feature.bottomsheet.presentation.state.BottomSheetFeatureState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class BottomSheetFeatureViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BottomSheetFeatureState())
    val uiState: StateFlow<BottomSheetFeatureState> = _uiState.asStateFlow()

    private val _sideEffect = Channel<BottomSheetFeatureSideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()

    fun onIntent(intent: BottomSheetFeatureIntent) {
        when (intent) {
            BottomSheetFeatureIntent.ShowBottomSheet -> {
                _uiState.updateState { it.copy(isBottomSheetVisible = true) }
            }
            BottomSheetFeatureIntent.DismissBottomSheet -> {
                _uiState.updateState { it.copy(isBottomSheetVisible = false) }
            }
            BottomSheetFeatureIntent.ClickActionButton -> {
                _uiState.updateState { it.copy(isBottomSheetVisible = false) }
                viewModelScope.launch {
                    _sideEffect.send(BottomSheetFeatureSideEffect.ShowToast("Ação do Bottom Sheet executada!"))
                }
            }
        }
    }
}
