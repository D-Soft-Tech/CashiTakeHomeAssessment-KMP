package com.adebayo.cashitakehomeassessment.utils

import com.adebayo.cashitakehomeassessment.data.dtos.MakePaymentRequestDTO
import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.domain.model.PaymentStatus
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.MakePaymentRequestModel

object EntityMapper {
    fun MakePaymentRequestModel.toDTO(): MakePaymentRequestDTO =
        MakePaymentRequestDTO(amount.toDouble().toString(), currency, recipientEmail, narration)

    fun TransactionResponseDTO.toModel(): TransactionResponseModel =
        TransactionResponseModel(
            transactionAmount,
            currency.toSupportedCurrency(),
            paymentStatus.toPaymentStatus(),
            recipientEmail,
            requestTime ?: "",
            responseMessage,
            transactionDateTime,
            transactionReference,
            narration ?: ""
        )

    private fun String.toSupportedCurrency(): SupportedCurrency = SupportedCurrency.valueOf(this)

    private fun String.toPaymentStatus(): PaymentStatus = PaymentStatus.entries
        .firstOrNull {
            it.name.equals(this, ignoreCase = true)
        }
        ?: PaymentStatus.PENDING // fallback value
}