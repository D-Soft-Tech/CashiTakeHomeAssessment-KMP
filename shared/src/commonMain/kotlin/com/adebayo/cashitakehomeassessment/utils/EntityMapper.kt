package com.adebayo.cashitakehomeassessment.utils

import com.adebayo.cashitakehomeassessment.data.dtos.MakePaymentRequestDTO
import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.MakePaymentRequestModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.PaymentStatus
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel

object EntityMapper {
    fun MakePaymentRequestModel.toDTO(): MakePaymentRequestDTO =
        MakePaymentRequestDTO(amount.toDouble().toString(), currency, recipientEmail, narration)

    fun TransactionResponseDTO.toModel(): TransactionResponseModel =
        TransactionResponseModel(
            amount.toString(),
            currency.toSupportedCurrency(),
            paymentStatus.toPaymentStatus(),
            recipientEmail,
            requestDateTime,
            responseMessage,
            transactionDateTime,
            transactionReference,
            narration
        )

    private fun String.toSupportedCurrency(): SupportedCurrency = SupportedCurrency.valueOf(this)

    private fun String.toPaymentStatus(): PaymentStatus = PaymentStatus.valueOf(this)
}