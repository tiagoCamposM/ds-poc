package com.example.designsystem.components.scaffold

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsIconButton
import com.example.designsystem.core.components.DsText

private const val SURFACE_TONAL_ELEVATION_DP = 3
private const val SURFACE_SHADOW_ELEVATION_DP = 8
private const val PADDING_CONTAINER_DP = 16
private const val BUTTON_HEIGHT_DP = 50
private const val SPACING_STANDARD_DP = 16

/**
 * Flexible base screen scaffold providing optional TopAppBar and title.
 * Ideal for lists (LazyColumn) or custom scroll layouts where consumer manages layout/padding.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StandardScreenScaffold(
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    actionButtonText: String? = null,
    onActionClick: (() -> Unit)? = null,
    isActionEnabled: Boolean = true,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            if (onBack != null || title != null) {
                TopAppBar(
                    title = title ?: { },
                    navigationIcon = {
                        if (onBack != null) {
                            DsIconButton(onClick = onBack) {
                                DsIcon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = stringResource(R.string.ds_scaffold_back)
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    )
                )
            }
        },
        bottomBar = {
            if (actionButtonText != null && onActionClick != null) {
                Surface(
                    tonalElevation = SURFACE_TONAL_ELEVATION_DP.dp,
                    shadowElevation = SURFACE_SHADOW_ELEVATION_DP.dp,
                    color = MaterialTheme.colorScheme.surface,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(PADDING_CONTAINER_DP.dp),
                    ) {
                        DsButton(
                            onClick = onActionClick,
                            enabled = isActionEnabled,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(BUTTON_HEIGHT_DP.dp),
                        ) {
                            DsText(
                                text = actionButtonText,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        content(innerPadding)
    }
}

/**
 * Specialized screen scaffold providing TopAppBar, title, and a FloatingActionButton.
 * Ideal for lists or management screens with a FAB.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldFormWithFloatingButton(
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    floatingActionButton: @Composable () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            if (onBack != null || title != null) {
                TopAppBar(
                    title = title ?: { },
                    navigationIcon = {
                        if (onBack != null) {
                            DsIconButton(onClick = onBack) {
                                DsIcon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = stringResource(R.string.ds_scaffold_back)
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    )
                )
            }
        },
        floatingActionButton = floatingActionButton
    ) { innerPadding ->
        content(innerPadding)
    }
}

/**
 * Specialized screen scaffold for forms and scrollable content.
 * Automatically wraps content in a vertical scrollable column with standard padding and spacing,
 * eliminating form scroll boilerplate.
 */
@Composable
fun FormScreenScaffold(
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    actionButtonText: String? = null,
    onActionClick: (() -> Unit)? = null,
    isActionEnabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    StandardScreenScaffold(
        modifier = modifier,
        onBack = onBack,
        title = title,
        actionButtonText = actionButtonText,
        onActionClick = onActionClick,
        isActionEnabled = isActionEnabled
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(PADDING_CONTAINER_DP.dp),
            verticalArrangement = Arrangement.spacedBy(SPACING_STANDARD_DP.dp)
        ) {
            content()
        }
    }
}
