package com.adebayo.cashitakehomeassessment.domain.model

data class MakePaymentRequestModel(
    val amount: String,
    val currency: String,
    val recipientEmail: String,
    val narration: String
)
