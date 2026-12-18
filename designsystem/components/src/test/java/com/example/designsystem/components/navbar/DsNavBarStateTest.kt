package com.example.designsystem.components.navbar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import com.example.designsystem.components.navbar.models.DsNavBarItemModel
import com.example.designsystem.components.navbar.state.DsNavBarState
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DsNavBarStateTest {

    private val item1 = DsNavBarItemModel(
        id = "home",
        label = "Home",
        selectedIcon = Icons.Default.Home
    )

    private val item2 = DsNavBarItemModel(
        id = "search",
        label = "Search",
        selectedIcon = Icons.Default.Search,
        badgeCount = 5
    )

    @Test
    fun selectedItem_returnsMatchingItem_whenIdExists() {
        val state = DsNavBarState(
            items = persistentListOf(item1, item2),
            selectedItemId = "search"
        )

        assertEquals(item2, state.selectedItem)
    }

    @Test
    fun selectedItem_returnsNull_whenIdDoesNotExist() {
        val state = DsNavBarState(
            items = persistentListOf(item1, item2),
            selectedItemId = "non_existent"
        )

        assertNull(state.selectedItem)
    }

    @Test
    fun displayIcon_returnsUnselectedIcon_whenSet() {
        val itemWithUnselected = item1.copy(unselectedIcon = Icons.Default.Search)
        assertEquals(Icons.Default.Search, itemWithUnselected.displayIcon)
    }

    @Test
    fun displayIcon_returnsSelectedIcon_whenUnselectedIconIsNull() {
        assertEquals(Icons.Default.Home, item1.displayIcon)
    }
}
