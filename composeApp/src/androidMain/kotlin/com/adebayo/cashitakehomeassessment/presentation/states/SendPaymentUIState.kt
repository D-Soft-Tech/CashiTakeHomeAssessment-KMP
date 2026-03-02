package com.adebayo.cashitakehomeassessment.presentation.states

import com.adebayo.cashitakehomeassessment.domain.model.SendPaymentScreenModel
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency

data class SendPaymentUIState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val data: SendPaymentScreenModel = SendPaymentScreenModel("", "", SupportedCurrency.USD)
)