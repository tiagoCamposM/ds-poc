package com.example.designsystem.components.navbar.state

import androidx.compose.runtime.Immutable
import com.example.designsystem.components.navbar.models.DsNavBarItemModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

/**
 * Immutable UI state for [DsNavBarComponent].
 *
 * @property items List of navigation items (destinations). Recommended size: 3 to 5 items according to Material Design 3.
 * @property selectedItemId The ID of the currently selected navigation destination.
 * @property alwaysShowLabel Whether labels should always be visible or only when selected. Defaults to true.
 */
@Immutable
data class DsNavBarState(
    val items: ImmutableList<DsNavBarItemModel> = persistentListOf(),
    val selectedItemId: String = "",
    val alwaysShowLabel: Boolean = true
) {
    val selectedItem: DsNavBarItemModel?
        get() = items.firstOrNull { it.id == selectedItemId }
}
