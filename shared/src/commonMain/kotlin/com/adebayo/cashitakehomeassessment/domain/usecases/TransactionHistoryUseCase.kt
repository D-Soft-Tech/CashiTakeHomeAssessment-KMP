package com.adebayo.cashitakehomeassessment.domain.usecases

import com.adebayo.cashitakehomeassessment.domain.repository.TransactionHistoryRepository
import com.adebayo.cashitakehomeassessment.utils.EntityMapper.toModel
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TransactionHistoryUseCase(
    private val transactionHistoryRepository: TransactionHistoryRepository
) {
    operator fun invoke(): Flow<List<TransactionResponseModel>> =
        transactionHistoryRepository.getTransactionHistory().map {
            it.map { transactionResponse -> transactionResponse.toModel() }
        }
}