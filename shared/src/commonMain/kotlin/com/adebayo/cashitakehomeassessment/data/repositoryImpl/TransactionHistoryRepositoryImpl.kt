package com.adebayo.cashitakehomeassessment.data.repositoryImpl

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.domain.repository.TransactionHistoryRepository
import com.adebayo.cashitakehomeassessment.platforms.fetchTransactionHistory
import kotlinx.coroutines.flow.Flow

class TransactionHistoryRepositoryImpl : TransactionHistoryRepository {
    override fun getTransactionHistory(): Flow<List<TransactionResponseDTO>> =
        fetchTransactionHistory()
}