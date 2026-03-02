package com.adebayo.cashitakehomeassessment.domain.usecases

import com.adebayo.cashitakehomeassessment.domain.model.MakePaymentRequestModel
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.repository.CashiPayRepository

class MakePaymentUseCase(
    private val cashiPayRepository: CashiPayRepository
) {
    suspend operator fun invoke(makePaymentRequestModel: MakePaymentRequestModel): TransactionResponseModel =
        cashiPayRepository.makePayment(makePaymentRequestModel)
}