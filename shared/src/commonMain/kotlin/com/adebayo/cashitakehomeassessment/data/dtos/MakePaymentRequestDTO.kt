package com.adebayo.cashitakehomeassessment.data.dtos

import kotlinx.serialization.Serializable

@Serializable
data class MakePaymentRequestDTO(
    val amount: String,
    val currency: String,
    val recipientEmail: String,
    val narration: String
)