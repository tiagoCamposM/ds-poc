package com.example.feature.calendar.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.core.extensions.updateState
import com.example.feature.calendar.presentation.intent.CalendarFeatureIntent
import com.example.feature.calendar.presentation.state.CalendarFeatureState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CalendarFeatureViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CalendarFeatureState())
    val uiState: StateFlow<CalendarFeatureState> = _uiState.asStateFlow()

    fun onIntent(intent: CalendarFeatureIntent) {
        when (intent) {
            is CalendarFeatureIntent.SelectTab -> {
                _uiState.updateState { it.copy(selectedTab = intent.tab) }
            }
            is CalendarFeatureIntent.SelectSingleDate -> {
                _uiState.updateState { it.copy(singleSelectedDate = intent.date) }
            }
            is CalendarFeatureIntent.ChangeSingleMonth -> {
                _uiState.updateState { it.copy(singleVisibleMonth = intent.month) }
            }
            is CalendarFeatureIntent.SelectRangeDates -> {
                _uiState.updateState { it.copy(rangeStartDate = intent.start, rangeEndDate = intent.end) }
            }
            is CalendarFeatureIntent.ChangeRangeMonth -> {
                _uiState.updateState { it.copy(rangeVisibleMonth = intent.month) }
            }
        }
    }
}
