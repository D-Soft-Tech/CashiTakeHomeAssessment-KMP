package com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.repository

import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.MakePaymentRequestModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel

interface CashiPayRepository {
    suspend fun makePayment(makePaymentRequestModel: MakePaymentRequestModel): TransactionResponseModel
}