package com.example.designsystem.components.navbar.models

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Domain model representing a single navigation bar item/destination.
 *
 * @property id Unique identifier for the destination (e.g. "home", "settings").
 * @property label Visible label text displayed below the icon.
 * @property selectedIcon Primary icon displayed when item is selected.
 * @property unselectedIcon Secondary icon displayed when item is unselected. Defaults to [selectedIcon].
 * @property badgeCount Optional notification count displayed in a badge. If 0, displays a dot badge. If null, no badge is displayed.
 * @property badgeText Optional text badge override (e.g., "NEW" or "99+"). Takes precedence over [badgeCount].
 * @property contentDescription Accessibility description. Defaults to [label].
 * @property enabled Whether the navigation item is interactive.
 */
@Immutable
data class DsNavBarItemModel(
    val id: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector? = null,
    val badgeCount: Int? = null,
    val badgeText: String? = null,
    val contentDescription: String? = null,
    val enabled: Boolean = true
) {
    val displayIcon: ImageVector
        get() = unselectedIcon ?: selectedIcon
}
