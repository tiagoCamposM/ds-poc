package com.example.feature.creditcard.presentation.state

import com.example.core.extensions.updateNested
import com.example.designsystem.components.creditcard.state.CreditCardFormState
import com.example.designsystem.components.creditcard.state.CreditCardScreenState
import com.example.feature.creditcard.business.CreditCardBusinessLogic
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Extension functions to simplify StateFlow updates for CreditCardFeatureState,
 * avoiding boilerplate `_uiState.update` and `copy` nesting.
 */
inline fun MutableStateFlow<CreditCardFeatureState>.updateScreen(
    crossinline transform: (CreditCardScreenState) -> CreditCardScreenState
) {
    updateNested(
        { it.screenState },
        { state, screen -> state.copy(screenState = screen) },
        transform
    )
}

inline fun MutableStateFlow<CreditCardFeatureState>.updateForm(
    businessLogic: CreditCardBusinessLogic,
    crossinline transform: (CreditCardFormState) -> CreditCardFormState
) {
    updateNested(
        { it.screenState.formState },
        { state, form -> state.copy(screenState = state.screenState.copy(formState = form)) },
        { currentForm ->
            val newForm = transform(currentForm)
            newForm.copy(isSubmitEnabled = businessLogic.validateForm(newForm))
        }
    )
}
