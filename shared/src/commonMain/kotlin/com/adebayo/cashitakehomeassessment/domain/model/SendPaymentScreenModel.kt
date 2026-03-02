package com.adebayo.cashitakehomeassessment.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class SendPaymentScreenModel(
    val recipientEmail: String,
    val amount: String,
    val currency: SupportedCurrency,
    val narration: String? = null,
    val transactionResponse: TransactionResponseModel? = null
)