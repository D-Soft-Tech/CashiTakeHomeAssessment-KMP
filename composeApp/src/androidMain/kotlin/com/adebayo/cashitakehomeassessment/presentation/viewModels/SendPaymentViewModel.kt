package com.adebayo.cashitakehomeassessment.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adebayo.cashitakehomeassessment.domain.DataValidator
import com.adebayo.cashitakehomeassessment.domain.usecases.MakePaymentUseCase
import com.adebayo.cashitakehomeassessment.presentation.events.SendPaymentScreenEvent
import com.adebayo.cashitakehomeassessment.presentation.events.SendPaymentScreenNavigation
import com.adebayo.cashitakehomeassessment.presentation.states.SendPaymentUIState
import com.adebayo.cashitakehomeassessment.presentation.uiUtils.UiUtil.toMakePaymentModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class SendPaymentViewModel(
    private val makePaymentUseCase: MakePaymentUseCase,
    private val dataValidator: DataValidator,
    private val ioDispatcher: CoroutineContext
) : ViewModel() {
    private val _sendPaymentState: MutableStateFlow<SendPaymentUIState> = MutableStateFlow(
        SendPaymentUIState()
    )
    val sendPaymentState: StateFlow<SendPaymentUIState> = _sendPaymentState.asStateFlow()

    private val _navigation: MutableSharedFlow<SendPaymentScreenNavigation> = MutableSharedFlow()
    val navigation: SharedFlow<SendPaymentScreenNavigation> = _navigation.asSharedFlow()

    fun onEvent(event: SendPaymentScreenEvent) {
        when (event) {
            is SendPaymentScreenEvent.OnRecipientEmail -> {
                viewModelScope.launch {
                    val data = _sendPaymentState.value.data
                    _sendPaymentState.emit(
                        _sendPaymentState.value.copy(data = data.copy(recipientEmail = event.recipientEmail))
                    )
                }
            }

            is SendPaymentScreenEvent.OnAmount -> {
                viewModelScope.launch {
                    val data = _sendPaymentState.value.data
                    _sendPaymentState.emit(
                        _sendPaymentState.value.copy(data = data.copy(amount = event.amount))
                    )
                }
            }

            is SendPaymentScreenEvent.OnCurrency -> {
                viewModelScope.launch {
                    val data = _sendPaymentState.value.data
                    _sendPaymentState.emit(
                        _sendPaymentState.value.copy(data = data.copy(currency = event.currency))
                    )
                }
            }

            is SendPaymentScreenEvent.OnNavigateTo -> {
                viewModelScope.launch {
                    if (event.navigation is SendPaymentScreenNavigation.ToTransactionDetails) {
                        delay(2_000) // To allow for showing the toast message for 2 seconds
                    }
                    _navigation.emit(event.navigation)
                }
            }

            is SendPaymentScreenEvent.OnNarration -> {
                viewModelScope.launch {
                    val data = _sendPaymentState.value.data
                    _sendPaymentState.emit(
                        _sendPaymentState.value.copy(data = data.copy(narration = event.narration))
                    )
                }
            }

            is SendPaymentScreenEvent.OnMakePayment -> {
                viewModelScope.launch(ioDispatcher) {
                    validateInput(_sendPaymentState.value)

                    // Proceed to make payment only if there are no more errors
                    if (_sendPaymentState.value.error == null) {
                        _sendPaymentState.emit(
                            _sendPaymentState.value.copy(
                                isLoading = true
                            )
                        )
                        try {
                            val response =
                                makePaymentUseCase.invoke(_sendPaymentState.value.data.toMakePaymentModel())
                            _sendPaymentState.emit(
                                _sendPaymentState.value.copy(
                                    isLoading = false,
                                    data = _sendPaymentState.value.data.copy(transactionResponse = response)
                                )
                            )
                        } catch (e: Exception) {
                            _sendPaymentState.emit(
                                _sendPaymentState.value.copy(
                                    isLoading = false,
                                    error = e.localizedMessage
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    private suspend fun validateInput(sendPaymentUIState: SendPaymentUIState) {
        val isEmailValid = dataValidator.isEmailValid(sendPaymentUIState.data.recipientEmail)
        val isAmountValid = dataValidator.isAmountValid(sendPaymentUIState.data.amount)
        val isCurrencySupported =
            dataValidator.isCurrencySupported(sendPaymentUIState.data.currency)
        if (!isEmailValid) {
            _sendPaymentState.emit(
                _sendPaymentState.value.copy(
                    isLoading = false,
                    error = "Invalid recipient email"
                )
            )
        } else if (!isAmountValid) {
            _sendPaymentState.emit(
                _sendPaymentState.value.copy(
                    isLoading = false,
                    error = "Amount must be greater than 0"
                )
            )
        } else if (!isCurrencySupported) {
            _sendPaymentState.emit(
                _sendPaymentState.value.copy(
                    isLoading = false,
                    error = "The selected currency ${sendPaymentUIState.data.currency.name} is not supported"
                )
            )
        } else {
            _sendPaymentState.emit(
                _sendPaymentState.value.copy(isLoading = false, error = null)
            )
        }
    }
}