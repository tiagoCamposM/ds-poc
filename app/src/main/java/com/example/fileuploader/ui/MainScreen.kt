package com.example.fileuploader.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.core.components.DsText
import com.example.fileuploader.R

private const val PADDING_CONTAINER_DP = 16
private const val SPACING_STANDARD_DP = 16
private const val SPACER_HEIGHT_DP = 4

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToFileUploader: () -> Unit,
    onNavigateToAddAddress: () -> Unit,
    onNavigateToEditAddress: () -> Unit,
    onNavigateToBottomSheet: () -> Unit,
    onNavigateToErrorScreen: () -> Unit,
    onNavigateToChart: () -> Unit,
    onNavigateToCalendarDemo: () -> Unit,
    onNavigateToCreditCard: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    DsText(
                        text = stringResource(R.string.main_title),
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                ),
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(PADDING_CONTAINER_DP.dp),
            verticalArrangement = Arrangement.spacedBy(SPACING_STANDARD_DP.dp),
        ) {
            DsText(
                text = stringResource(R.string.main_available_components),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            ElevatedCard(
                onClick = onNavigateToFileUploader,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_file_uploader_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_file_uploader_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToAddAddress,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_address_add_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_address_add_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToEditAddress,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_address_edit_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_address_edit_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToBottomSheet,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_bottom_sheet_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_bottom_sheet_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToErrorScreen,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_error_screen_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_error_screen_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToChart,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_chart_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_chart_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToCalendarDemo,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_calendar_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_calendar_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            ElevatedCard(
                onClick = onNavigateToCreditCard,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(PADDING_CONTAINER_DP.dp),
                ) {
                    DsText(
                        text = stringResource(R.string.main_credit_card_title),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Spacer(modifier = Modifier.height(SPACER_HEIGHT_DP.dp))
                    DsText(
                        text = stringResource(R.string.main_credit_card_desc),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
