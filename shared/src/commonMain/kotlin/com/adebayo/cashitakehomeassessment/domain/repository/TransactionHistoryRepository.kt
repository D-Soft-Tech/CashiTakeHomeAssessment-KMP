package com.adebayo.cashitakehomeassessment.domain.repository

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import kotlinx.coroutines.flow.Flow

interface TransactionHistoryRepository {
    fun getTransactionHistory(): Flow<List<TransactionResponseDTO>>
}