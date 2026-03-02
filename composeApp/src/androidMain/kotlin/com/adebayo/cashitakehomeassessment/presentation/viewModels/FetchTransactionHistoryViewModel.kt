package com.adebayo.cashitakehomeassessment.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adebayo.cashitakehomeassessment.domain.usecases.TransactionHistoryUseCase
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class FetchTransactionHistoryViewModel(
    transactionHistoryUseCase: TransactionHistoryUseCase
) : ViewModel() {
    val transactionHistory: StateFlow<List<TransactionResponseModel>> =
        transactionHistoryUseCase.invoke().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
}