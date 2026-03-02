package com.adebayo.cashitakehomeassessment.presentation.states

import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel

data class TransactionHistoryUIState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val data: List<TransactionResponseModel> = emptyList()
)