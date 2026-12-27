package com.example.feature.creditcard.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.designsystem.components.creditcard.intent.CreditCardIntent
import com.example.designsystem.components.creditcard.models.CreditCard
import com.example.designsystem.components.creditcard.models.CreditCardBrand
import com.example.designsystem.components.creditcard.state.CreditCardFormState
import com.example.designsystem.components.creditcard.state.CreditCardScreenState
import com.example.feature.creditcard.business.CreditCardBusinessLogic
import com.example.feature.creditcard.presentation.sideeffect.CreditCardFeatureSideEffect
import com.example.feature.creditcard.presentation.state.CreditCardFeatureState
import com.example.feature.creditcard.presentation.state.updateForm
import com.example.feature.creditcard.presentation.state.updateScreen
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class CreditCardFeatureViewModel(
    private val businessLogic: CreditCardBusinessLogic = CreditCardBusinessLogic()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CreditCardFeatureState(
            screenState = CreditCardScreenState(
                cards = listOf(
                    CreditCard(
                        id = "1",
                        last4 = "4242",
                        cardholderName = "JOAO SILVA",
                        expiryDate = "12/28",
                        brand = CreditCardBrand.VISA,
                        isDefault = true
                    )
                )
            )
        )
    )
    val uiState: StateFlow<CreditCardFeatureState> = _uiState.asStateFlow()

    private val _sideEffect = Channel<CreditCardFeatureSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<CreditCardFeatureSideEffect> = _sideEffect.receiveAsFlow()

    fun onIntent(intent: CreditCardIntent) {
        when (intent) {
            is CreditCardIntent.UpdateCardNumber -> {
                val raw = intent.number.filter { it.isDigit() }.take(19)
                _uiState.updateForm(businessLogic) { it.copy(rawNumber = raw) }
            }
            CreditCardIntent.ClearCardNumber -> {
                _uiState.updateForm(businessLogic) { it.copy(rawNumber = "") }
            }
            is CreditCardIntent.UpdateCardholderName -> {
                val name = intent.name.uppercase()
                _uiState.updateForm(businessLogic) { it.copy(cardholderName = name) }
            }
            is CreditCardIntent.UpdateExpiryDate -> {
                val digits = intent.expiry.filter { it.isDigit() }.take(4)
                val formatted = if (digits.length > 2) {
                    "${digits.take(2)}/${digits.drop(2)}"
                } else {
                    digits
                }
                _uiState.updateForm(businessLogic) { it.copy(expiryDate = formatted) }
            }
            is CreditCardIntent.UpdateCvv -> {
                val cvv = intent.cvv.filter { it.isDigit() }.take(4)
                _uiState.updateForm(businessLogic) { it.copy(cvv = cvv) }
            }
            CreditCardIntent.SubmitCard -> {
                val form = _uiState.value.screenState.formState
                if (businessLogic.validateForm(form)) {
                    val newCard = businessLogic.createCard(form, _uiState.value.screenState.cards)
                    _uiState.updateScreen { screen ->
                        screen.copy(
                            cards = screen.cards + newCard,
                            isAddBottomSheetOpen = false,
                            formState = CreditCardFormState()
                        )
                    }
                    viewModelScope.launch {
                        _sideEffect.send(CreditCardFeatureSideEffect.ShowToast("Cartão cadastrado com sucesso!"))
                    }
                }
            }
            CreditCardIntent.OpenAddBottomSheet -> {
                _uiState.updateScreen { it.copy(isAddBottomSheetOpen = true) }
            }
            CreditCardIntent.CloseAddBottomSheet -> {
                _uiState.updateScreen { it.copy(isAddBottomSheetOpen = false, formState = CreditCardFormState()) }
            }
            is CreditCardIntent.DeleteCard -> {
                _uiState.updateScreen { screen ->
                    val updatedCards = businessLogic.deleteCard(screen.cards, intent.cardId)
                    screen.copy(cards = updatedCards)
                }
                viewModelScope.launch {
                    _sideEffect.send(CreditCardFeatureSideEffect.ShowToast("Cartão excluído."))
                }
            }
            is CreditCardIntent.SetDefaultCard -> {
                _uiState.updateScreen { screen ->
                    val updatedCards = businessLogic.setDefaultCard(screen.cards, intent.cardId)
                    screen.copy(cards = updatedCards)
                }
                viewModelScope.launch {
                    _sideEffect.send(CreditCardFeatureSideEffect.ShowToast("Cartão definido como principal."))
                }
            }
        }
    }
}
