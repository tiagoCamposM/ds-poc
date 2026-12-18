package com.example.designsystem.components.navbar.preview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.navbar.models.DsNavBarItemModel
import com.example.designsystem.components.navbar.state.DsNavBarState
import com.example.designsystem.components.navbar.ui.DsNavBarComponent
import kotlinx.collections.immutable.persistentListOf

private val sampleNavBarItems = persistentListOf(
    DsNavBarItemModel(
        id = "home",
        label = "Início",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    DsNavBarItemModel(
        id = "search",
        label = "Buscar",
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search,
        badgeCount = 3
    ),
    DsNavBarItemModel(
        id = "profile",
        label = "Perfil",
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        badgeText = "NEW"
    ),
    DsNavBarItemModel(
        id = "settings",
        label = "Ajustes",
        selectedIcon = Icons.Filled.Settings,
        unselectedIcon = Icons.Outlined.Settings,
        enabled = false
    )
)

@Preview(showBackground = true, name = "DsNavBar Default Interactive")
@Composable
private fun DsNavBarInteractivePreview() {
    MaterialTheme {
        var selectedId by remember { mutableStateOf("home") }
        DsNavBarComponent(
            items = sampleNavBarItems,
            selectedItemId = selectedId,
            onItemSelected = { selectedId = it.id }
        )
    }
}

@Preview(showBackground = true, name = "DsNavBar Standard vs Selected Only Labels")
@Composable
private fun DsNavBarVariantsPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DsNavBarComponent(
                state = DsNavBarState(
                    items = sampleNavBarItems,
                    selectedItemId = "search",
                    alwaysShowLabel = true
                ),
                onItemSelected = {}
            )

            DsNavBarComponent(
                state = DsNavBarState(
                    items = sampleNavBarItems,
                    selectedItemId = "profile",
                    alwaysShowLabel = false
                ),
                onItemSelected = {}
            )
        }
    }
}
