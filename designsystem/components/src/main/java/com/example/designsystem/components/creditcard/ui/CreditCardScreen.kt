package com.example.designsystem.components.creditcard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.designsystem.components.R
import com.example.designsystem.components.creditcard.intent.CreditCardIntent
import com.example.designsystem.components.creditcard.state.CreditCardScreenState
import com.example.designsystem.components.scaffold.ScaffoldFormWithFloatingButton
import com.example.designsystem.core.components.DsButton
import com.example.designsystem.core.components.DsText

/**
 * Stateless Screen component for viewing and managing registered credit cards.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditCardScreen(
    modifier: Modifier = Modifier,
    state: CreditCardScreenState,
    onIntent: (CreditCardIntent) -> Unit,
    onBack: (() -> Unit)? = null,
) {
    ScaffoldFormWithFloatingButton(
        modifier = modifier,
        onBack = onBack,
        title = { DsText(text = stringResource(R.string.ds_credit_card_title), style = MaterialTheme.typography.titleLarge) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onIntent(CreditCardIntent.OpenAddBottomSheet) }
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = stringResource(R.string.ds_credit_card_add_first))
            }
        }
    ) { paddingValues ->
        if (!state.hasCards) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    DsText(
                        text = stringResource(R.string.ds_credit_card_empty),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    DsButton(
                        onClick = { onIntent(CreditCardIntent.OpenAddBottomSheet) }
                    ) {
                        DsText(text = stringResource(R.string.ds_credit_card_add_first))
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(state.cards, key = { it.id }) { card ->
                    Column {
                        CreditCardCardView(card = card)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (!card.isDefault) {
                                TextButton(
                                    onClick = { onIntent(CreditCardIntent.SetDefaultCard(card.id)) }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        modifier = Modifier.padding(end = 4.dp)
                                    )
                                    DsText(text = stringResource(R.string.ds_credit_card_make_principal))
                                }
                            } else {
                                DsText(
                                    text = stringResource(R.string.ds_credit_card_principal),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 8.dp)
                                )
                            }

                            Spacer(modifier = Modifier.weight(1f))

                            IconButton(
                                onClick = { onIntent(CreditCardIntent.DeleteCard(card.id)) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = stringResource(R.string.ds_credit_card_delete),
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }

        if (state.isAddBottomSheetOpen) {
            CreditCardBottomSheet(
                formState = state.formState,
                onIntent = onIntent,
                onDismiss = { onIntent(CreditCardIntent.CloseAddBottomSheet) }
            )
        }
    }
}
