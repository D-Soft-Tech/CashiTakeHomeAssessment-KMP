package com.adebayo.cashitakehomeassessment.platforms

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import io.ktor.client.engine.HttpClientEngine
import kotlinx.coroutines.flow.Flow


interface HttpClientEngineProvider {
    val httpClientEngine: HttpClientEngine
}

expect fun providesHttpClientEngine(): HttpClientEngine

expect fun fetchTransactionHistory(): Flow<List<TransactionResponseDTO>>