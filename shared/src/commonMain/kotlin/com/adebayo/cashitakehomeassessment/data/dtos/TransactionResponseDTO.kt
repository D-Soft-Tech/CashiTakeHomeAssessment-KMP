package com.adebayo.cashitakehomeassessment.data.dtos

import kotlinx.serialization.Serializable

@Serializable
data class TransactionResponseDTO(
    val amount: Double,
    val currency: String,
    val paymentStatus: String,
    val recipientEmail: String,
    val requestDateTime: String,
    val responseMessage: String,
    val transactionDateTime: String,
    val transactionReference: String,
    val narration: String
)