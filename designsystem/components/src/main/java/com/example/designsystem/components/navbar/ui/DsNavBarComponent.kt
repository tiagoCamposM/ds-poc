package com.example.designsystem.components.navbar.ui

import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.designsystem.components.navbar.models.DsNavBarItemModel
import com.example.designsystem.components.navbar.state.DsNavBarState
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsNavigationBar
import com.example.designsystem.core.components.DsNavigationBarItem
import com.example.designsystem.core.components.DsText
import kotlinx.collections.immutable.ImmutableList

/**
 * High-level data-driven Material Design 3 Navigation Bar Component.
 *
 * Follows Material 3 guidelines for bottom navigation layout, styling, accessibility, and badges.
 *
 * @param state Immutable state specifying items, selection, and display options.
 * @param onItemSelected Callback triggered when a navigation item is tapped.
 * @param modifier Custom modifier for styling/layout adjustment.
 */
@Composable
fun DsNavBarComponent(
    state: DsNavBarState,
    onItemSelected: (DsNavBarItemModel) -> Unit,
    modifier: Modifier = Modifier
) {
    DsNavigationBar(modifier = modifier) {
        state.items.forEach { item ->
            val isSelected = item.id == state.selectedItemId
            val iconToDraw = if (isSelected) item.selectedIcon else item.displayIcon

            DsNavigationBarItem(
                selected = isSelected,
                onClick = { onItemSelected(item) },
                enabled = item.enabled,
                alwaysShowLabel = state.alwaysShowLabel,
                icon = {
                    DsNavBarBadgeWrapper(item = item) {
                        DsIcon(
                            imageVector = iconToDraw,
                            contentDescription = item.contentDescription ?: item.label
                        )
                    }
                },
                label = {
                    DsText(
                        text = item.label,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            )
        }
    }
}

/**
 * Convenient overload accepting items list and current selection ID directly.
 */
@Composable
fun DsNavBarComponent(
    items: ImmutableList<DsNavBarItemModel>,
    selectedItemId: String,
    onItemSelected: (DsNavBarItemModel) -> Unit,
    modifier: Modifier = Modifier,
    alwaysShowLabel: Boolean = true
) {
    DsNavBarComponent(
        state = DsNavBarState(
            items = items,
            selectedItemId = selectedItemId,
            alwaysShowLabel = alwaysShowLabel
        ),
        onItemSelected = onItemSelected,
        modifier = modifier
    )
}

@Composable
private fun DsNavBarBadgeWrapper(
    item: DsNavBarItemModel,
    content: @Composable () -> Unit
) {
    val badgeText = item.badgeText
    val badgeCount = item.badgeCount
    val hasBadgeText = !badgeText.isNullOrEmpty()
    val hasBadgeCount = badgeCount != null

    if (hasBadgeText || hasBadgeCount) {
        BadgedBox(
            badge = {
                Badge {
                    when {
                        badgeText != null && badgeText.isNotEmpty() -> DsText(text = badgeText)
                        badgeCount != null && badgeCount > 0 -> {
                            val badgeString = if (badgeCount > 99) "99+" else badgeCount.toString()
                            DsText(text = badgeString)
                        }
                    }
                }
            }
        ) {
            content()
        }
    } else {
        content()
    }
}
