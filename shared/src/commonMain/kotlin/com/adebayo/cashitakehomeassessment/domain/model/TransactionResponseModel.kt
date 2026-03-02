package com.adebayo.cashitakehomeassessment.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class TransactionResponseModel(
    val amount: String,
    val currency: SupportedCurrency,
    val paymentStatus: PaymentStatus,
    val recipientEmail: String,
    val requestDateTime: String,
    val responseMessage: String,
    val transactionDateTime: String,
    val transactionReference: String,
    val narration: String
)