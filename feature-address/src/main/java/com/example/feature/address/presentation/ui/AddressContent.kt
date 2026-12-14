package com.example.feature.address.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.designsystem.components.address.AddressFormComponent
import com.example.designsystem.components.address.intent.AddressFormIntent
import com.example.designsystem.components.address.state.AddressFormState

@Composable
fun AddressContent(
    formState: AddressFormState,
    onIntent: (AddressFormIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    AddressFormComponent(
        state = formState,
        onIntent = onIntent,
        modifier = modifier
    )
}
