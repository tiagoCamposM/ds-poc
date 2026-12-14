package com.example.feature.calendar.presentation.mapper

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.feature.calendar.R
import com.example.feature.calendar.presentation.state.CalendarFeatureState
import java.time.format.DateTimeFormatter

@Composable
fun CalendarFeatureState.toSelectionSummary(dateFormatter: DateTimeFormatter): String {
    return if (selectedTab == 0) {
        singleSelectedDate?.let {
            stringResource(R.string.calendar_demo_selected_single, it.format(dateFormatter))
        } ?: stringResource(R.string.calendar_demo_none)
    } else {
        if (rangeStartDate != null && rangeEndDate != null) {
            stringResource(
                R.string.calendar_demo_selected_range,
                rangeStartDate.format(dateFormatter),
                rangeEndDate.format(dateFormatter),
            )
        } else if (rangeStartDate != null) {
            stringResource(
                R.string.calendar_demo_start_selected,
                rangeStartDate.format(dateFormatter),
            )
        } else {
            stringResource(R.string.calendar_demo_none)
        }
    }
}
