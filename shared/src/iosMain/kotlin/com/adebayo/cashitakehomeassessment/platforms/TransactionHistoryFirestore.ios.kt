package com.adebayo.cashitakehomeassessment.platforms

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

actual fun fetchTransactionHistory(): Flow<List<TransactionResponseDTO>> = flow {
    // TODO: Implement using Firebase iOS SDK
    emit(
        listOf(
            TransactionResponseDTO(
                6000.00,
                "USD",
                "Successful",
                "oloyedeadebayoolawale@gmail.com",
                "2026-02-28 05:42 26 pm",
                "Approved Successfully",
                "2026-02-28 05:42 36 pm",
                "01ab234cd",
                "Transaction from iOS app"
            )
        )
    )
}