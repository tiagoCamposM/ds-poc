package com.example.designsystem.components.linechart.ui.subcomponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.linechart.intent.LineChartIntent
import com.example.designsystem.components.linechart.models.LineChartPreset
import com.example.designsystem.core.components.DsText
import kotlinx.collections.immutable.ImmutableList

private const val SPACING_PRESET_CHIPS_DP = 8

@Composable
internal fun LineChartPresets(
    presets: ImmutableList<LineChartPreset>,
    selectedPresetId: String?,
    onIntent: (LineChartIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SPACING_PRESET_CHIPS_DP.dp),
    ) {
        items(presets, key = { preset -> preset.id }) { preset ->
            val isSelected = preset.id == selectedPresetId
            AssistChip(
                onClick = { onIntent(LineChartIntent.SelectPreset(preset.id)) },
                label = { DsText(text = preset.label) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant,
                    labelColor = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            )
        }
    }
}
