package com.adebayo.cashitakehomeassessment.data.dtos

import kotlinx.serialization.Serializable

@Serializable
data class TransactionResponseDTO(
    var transactionAmount: String = "0.0",
    var currency: String = "",
    var paymentStatus: String = "",
    var recipientEmail: String = "",
    var requestTime: String? = "",
    var responseMessage: String = "",
    var transactionDateTime: String = "",
    var transactionReference: String = "",
    var narration: String? = ""
)