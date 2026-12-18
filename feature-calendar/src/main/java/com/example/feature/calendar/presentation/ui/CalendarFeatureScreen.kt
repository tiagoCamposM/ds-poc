package com.example.feature.calendar.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.designsystem.components.calendar.ui.DateRangeCalendar
import com.example.designsystem.components.calendar.ui.SingleDateCalendar
import com.example.designsystem.components.scaffold.StandardScreenScaffold
import com.example.designsystem.core.components.DsText
import com.example.feature.calendar.R
import com.example.feature.calendar.presentation.intent.CalendarFeatureIntent
import com.example.feature.calendar.presentation.mapper.toSelectionSummary
import com.example.feature.calendar.presentation.state.CalendarFeatureState
import com.example.feature.calendar.presentation.viewmodel.CalendarFeatureViewModel
import java.time.format.DateTimeFormatter

@Composable
fun CalendarFeatureScreen(
    viewModel: CalendarFeatureViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CalendarFeatureContent(
        uiState = uiState,
        onIntent = viewModel::onIntent,
        onBack = onBack,
        modifier = modifier,
    )
}

@Composable
fun CalendarFeatureContent(
    uiState: CalendarFeatureState,
    onIntent: (CalendarFeatureIntent) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dateFormatter = remember { DateTimeFormatter.ofPattern("dd/MM/yyyy") }
    val selectionSummary = uiState.toSelectionSummary(dateFormatter)

    StandardScreenScaffold(
        modifier = modifier,
        onBack = onBack,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            CalendarFeatureTabs(
                selectedTab = uiState.selectedTab,
                onTabSelected = { tab -> onIntent(CalendarFeatureIntent.SelectTab(tab)) },
            )

            CalendarSelectionSummaryCard(
                selectionSummary = selectionSummary,
            )

            CalendarSelectionArea(
                uiState = uiState,
                onIntent = onIntent,
            )
        }
    }
}

@Composable
private fun CalendarFeatureTabs(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
) {
    PrimaryTabRow(selectedTabIndex = selectedTab) {
        Tab(
            selected = selectedTab == 0,
            onClick = { onTabSelected(0) },
            text = { DsText(text = stringResource(R.string.calendar_demo_single_tab)) },
        )
        Tab(
            selected = selectedTab == 1,
            onClick = { onTabSelected(1) },
            text = { DsText(text = stringResource(R.string.calendar_demo_range_tab)) },
        )
    }
}

@Composable
private fun CalendarSelectionSummaryCard(
    selectionSummary: String,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            DsText(
                text = stringResource(R.string.calendar_demo_status_label),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            DsText(
                text = selectionSummary,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Composable
private fun CalendarSelectionArea(
    uiState: CalendarFeatureState,
    onIntent: (CalendarFeatureIntent) -> Unit,
) {
    if (uiState.selectedTab == 0) {
        SingleDateCalendar(
            selectedDate = uiState.singleSelectedDate,
            visibleMonth = uiState.singleVisibleMonth,
            onDateSelected = { date -> onIntent(CalendarFeatureIntent.SelectSingleDate(date)) },
            onMonthChanged = { month -> onIntent(CalendarFeatureIntent.ChangeSingleMonth(month)) },
            modifier = Modifier.fillMaxWidth(),
        )
    } else {
        DateRangeCalendar(
            startDate = uiState.rangeStartDate,
            endDate = uiState.rangeEndDate,
            visibleMonth = uiState.rangeVisibleMonth,
            onRangeSelected = { start, end ->
                onIntent(CalendarFeatureIntent.SelectRangeDates(start, end))
            },
            onMonthChanged = { month -> onIntent(CalendarFeatureIntent.ChangeRangeMonth(month)) },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
