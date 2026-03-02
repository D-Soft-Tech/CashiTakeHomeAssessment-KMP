package com.adebayo.cashitakehomeassessment.data.repositoryImpl

import com.adebayo.cashitakehomeassessment.data.remote.apiService.CashiPayBackendApiService
import com.adebayo.cashitakehomeassessment.utils.EntityMapper.toDTO
import com.adebayo.cashitakehomeassessment.utils.EntityMapper.toModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.MakePaymentRequestModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.repository.CashiPayRepository

class CashiPayRepositoryImpl(
    private val cashiPayBackendApiService: CashiPayBackendApiService
) : CashiPayRepository {
    override suspend fun makePayment(makePaymentRequestModel: MakePaymentRequestModel): TransactionResponseModel =
        cashiPayBackendApiService.makePayment(makePaymentRequestModel.toDTO()).toModel()
}