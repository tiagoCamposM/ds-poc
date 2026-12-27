package com.example.feature.creditcard.presentation.ui

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.designsystem.components.creditcard.ui.CreditCardScreen
import com.example.feature.creditcard.presentation.sideeffect.CreditCardFeatureSideEffect
import com.example.feature.creditcard.presentation.viewmodel.CreditCardFeatureViewModel

@Composable
fun CreditCardFeatureScreen(
    viewModel: CreditCardFeatureViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                is CreditCardFeatureSideEffect.ShowToast -> {
                    Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
                }
                CreditCardFeatureSideEffect.NavigateBack -> {
                    onBack()
                }
            }
        }
    }

    CreditCardScreen(
        state = uiState.screenState,
        onIntent = viewModel::onIntent,
        onBack = onBack,
        modifier = modifier
    )
}
