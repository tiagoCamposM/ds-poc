package com.example.feature.bottomsheet.presentation.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.designsystem.components.bottomsheet.DesignSystemBottomSheet
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsIcon
import com.example.designsystem.core.components.DsIconButton
import com.example.designsystem.core.components.DsText
import com.example.feature.bottomsheet.R
import com.example.feature.bottomsheet.presentation.intent.BottomSheetFeatureIntent
import com.example.feature.bottomsheet.presentation.mapper.toBottomSheetState
import com.example.feature.bottomsheet.presentation.sideeffect.BottomSheetFeatureSideEffect
import com.example.feature.bottomsheet.presentation.state.BottomSheetFeatureState
import com.example.feature.bottomsheet.presentation.viewmodel.BottomSheetFeatureViewModel

private const val BLUR_RADIUS_DP = 16
private const val PADDING_CONTAINER_DP = 16

@Composable
fun BottomSheetScreen(
    viewModel: BottomSheetFeatureViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                is BottomSheetFeatureSideEffect.ShowToast -> {
                    Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
                }
                BottomSheetFeatureSideEffect.NavigateBack -> {
                    onBack()
                }
            }
        }
    }

    BottomSheetContent(
        uiState = uiState,
        onIntent = viewModel::onIntent,
        onBack = onBack,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetContent(
    uiState: BottomSheetFeatureState,
    onIntent: (BottomSheetFeatureIntent) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val componentState = uiState.toBottomSheetState()

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (uiState.isBottomSheetVisible) {
                        Modifier.blur(BLUR_RADIUS_DP.dp)
                    } else {
                        Modifier
                    }
                ),
            topBar = {
                TopAppBar(
                    title = { DsText(text = stringResource(R.string.bottom_sheet_screen_title)) },
                    navigationIcon = {
                        DsIconButton(onClick = onBack) {
                            DsIcon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.bottom_sheet_back_desc),
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ),
                )
            },
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(PADDING_CONTAINER_DP.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                DsButton(
                    onClick = { onIntent(BottomSheetFeatureIntent.ShowBottomSheet) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    DsText(text = stringResource(R.string.bottom_sheet_show_button))
                }
            }
        }

        DesignSystemBottomSheet(
            state = componentState,
            onDismiss = { onIntent(BottomSheetFeatureIntent.DismissBottomSheet) },
            onActionClick = { onIntent(BottomSheetFeatureIntent.ClickActionButton) },
        )
    }
}
