package com.example.designsystem.components.calendar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.calendar.util.calculateDateRangeSelection
import com.example.designsystem.components.calendar.util.formatHeaderTitle
import com.example.designsystem.components.calendar.util.isDateInRange
import com.example.designsystem.core.components.DsText
import java.time.LocalDate
import java.time.YearMonth
import java.util.Locale

@Composable
fun DateRangeCalendar(
    startDate: LocalDate?,
    endDate: LocalDate?,
    visibleMonth: YearMonth,
    onRangeSelected: (LocalDate?, LocalDate?) -> Unit,
    onMonthChanged: (YearMonth) -> Unit,
    modifier: Modifier = Modifier,
) {
    val configuration = LocalConfiguration.current
    val locale = remember(configuration) {
        configuration.locales[0] ?: Locale.getDefault()
    }
    val headerTitle = remember(visibleMonth, locale) {
        formatHeaderTitle(visibleMonth, locale)
    }

    BaseCalendar(
        headerTitle = headerTitle,
        visibleMonth = visibleMonth,
        onPreviousMonth = { onMonthChanged(visibleMonth.minusMonths(1)) },
        onNextMonth = { onMonthChanged(visibleMonth.plusMonths(1)) },
        modifier = modifier,
    ) { date ->
        val isStart = date == startDate
        val isEnd = date == endDate
        val isInRange = isDateInRange(date, startDate, endDate)
        val isHighlighted = isStart || isEnd || isInRange

        val backgroundColor = when {
            isStart || isEnd -> MaterialTheme.colorScheme.primary
            isInRange -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
            else -> Color.Transparent
        }

        val contentColor = when {
            isStart || isEnd -> MaterialTheme.colorScheme.onPrimary
            isInRange -> MaterialTheme.colorScheme.onPrimaryContainer
            else -> MaterialTheme.colorScheme.onSurface
        }

        Box(
            modifier = Modifier
                .aspectRatio(1f)
                .padding(2.dp)
                .clip(CircleShape)
                .background(backgroundColor)
                .clickable(
                    role = Role.Button,
                    onClick = {
                        val selection = calculateDateRangeSelection(date, startDate, endDate)
                        onRangeSelected(selection.startDate, selection.endDate)
                    },
                ),
            contentAlignment = Alignment.Center,
        ) {
            DsText(
                text = date.dayOfMonth.toString(),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
                color = contentColor,
            )
        }
    }
}
