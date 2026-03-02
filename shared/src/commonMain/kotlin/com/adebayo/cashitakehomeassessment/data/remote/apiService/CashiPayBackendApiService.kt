package com.adebayo.cashitakehomeassessment.data.remote.apiService

import com.adebayo.cashitakehomeassessment.data.dtos.MakePaymentRequestDTO
import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO

interface CashiPayBackendApiService {
    suspend fun makePayment(makePaymentRequestDTO: MakePaymentRequestDTO): TransactionResponseDTO
}