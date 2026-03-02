package com.adebayo.cashitakehomeassessment.platforms

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.utils.ApiEndpoints
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

actual fun fetchTransactionHistory(): Flow<List<TransactionResponseDTO>> = callbackFlow {
    val listener = FirebaseFirestore.getInstance()
        .collection(ApiEndpoints.FIRESTORE_PAYMENT_COLLECTION_PATH.url)
        .addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
            } else {
                val list =
                    snapshot?.toObjects(TransactionResponseDTO::class.java)?.toList() ?: emptyList()
                trySend(list)
            }
        }
    awaitClose { listener.remove() }
}