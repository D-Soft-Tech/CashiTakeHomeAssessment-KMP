package com.adebayo.cashitakehomeassessment.platforms

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.utils.ApiEndpoints
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

actual fun fetchTransactionHistory(): Flow<List<TransactionResponseDTO>> =
    FirebaseFirestore.getInstance()
        .collection(ApiEndpoints.FIRESTORE_PAYMENT_COLLECTION_PATH.url).snapshots()
        .map { snapshots ->
            snapshots.documents.mapNotNull { it.toTransactionResponseDTO() }
        }

private fun DocumentSnapshot.toTransactionResponseDTO(): TransactionResponseDTO? {
    if (!exists()) return null
    return TransactionResponseDTO(
        recipientEmail = getString("recipientEmail") ?: "",
        transactionAmount = get("transactionAmount").let{it?.toString() ?: "0.0" }.toDouble(),
        currency = getString("currency") ?: "",
        paymentStatus = getString("paymentStatus") ?: "",
        requestTime = getString("requestTime") ?: "",
        responseMessage = getString("responseMessage") ?: "",
        transactionDateTime = (get("requestTime")).toString(),
        transactionReference = id,
        narration = getString("narration")
    )
}