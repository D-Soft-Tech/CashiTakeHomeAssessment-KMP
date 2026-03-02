package com.adebayo.cashitakehomeassessment.presentation.events

import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel

sealed class TransactionHistoryScreenEvent {
    data class OnTransactionClicked(val clickedTransaction: TransactionResponseModel) :
        TransactionHistoryScreenEvent()

    object OnNavigateToSendNewPayment : TransactionHistoryScreenEvent()
}