package com.adebayo.cashitakehomeassessment.domain.model

import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.MakePaymentRequestModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel
import kotlinx.serialization.Serializable

@Serializable
data class SendPaymentScreenModel(
    val recipientEmail: String,
    val amount: String,
    val currency: SupportedCurrency,
    val narration: String? = null,
    val transactionResponse: TransactionResponseModel? = null
)