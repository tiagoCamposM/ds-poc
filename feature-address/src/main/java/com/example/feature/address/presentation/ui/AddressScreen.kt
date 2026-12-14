package com.example.feature.address.presentation.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.designsystem.components.address.state.AddressFormState
import com.example.designsystem.components.scaffold.FormScreenScaffold
import com.example.feature.address.R
import com.example.feature.address.presentation.intent.AddressIntent
import com.example.feature.address.presentation.mapper.toAddressFormState
import com.example.feature.address.presentation.mapper.toAddressIntent
import com.example.feature.address.presentation.sideeffect.AddressSideEffect
import com.example.feature.address.presentation.viewmodel.AddressViewModel

@Composable
fun AddressScreen(
    viewModel: AddressViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val formState = uiState.toAddressFormState()

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                is AddressSideEffect.ShowMessage -> { }
                AddressSideEffect.NavigateBack -> onBack()
            }
        }
    }

    AddressScreenContent(
        formState = formState,
        isEditMode = uiState.isEditMode,
        isFormValid = uiState.isFormValid,
        onIntent = viewModel::onIntent,
        onBack = onBack,
        modifier = modifier
    )
}

@Composable
fun AddressScreenContent(
    formState: AddressFormState,
    isEditMode: Boolean,
    isFormValid: Boolean,
    onIntent: (AddressIntent) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val actionButtonText = if (isEditMode) {
        stringResource(R.string.address_update_button)
    } else {
        stringResource(R.string.address_save_button)
    }

    FormScreenScaffold(
        onBack = onBack,
        actionButtonText = actionButtonText,
        onActionClick = { onIntent(AddressIntent.SaveAddress) },
        isActionEnabled = isFormValid,
        modifier = modifier
    ) {
        AddressContent(
            formState = formState,
            onIntent = { dsIntent -> onIntent(dsIntent.toAddressIntent()) },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
