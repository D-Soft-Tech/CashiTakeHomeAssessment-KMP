package com.adebayo.cashitakehomeassessment.presentation.states

import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel

data class TransactionHistoryUIState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val data: List<TransactionResponseModel> = emptyList()
)