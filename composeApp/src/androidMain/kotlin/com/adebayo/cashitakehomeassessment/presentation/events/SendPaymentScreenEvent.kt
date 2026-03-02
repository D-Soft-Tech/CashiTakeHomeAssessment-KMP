package com.adebayo.cashitakehomeassessment.presentation.events

import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.TransactionResponseModel

sealed class SendPaymentScreenEvent {
    object OnMakePayment : SendPaymentScreenEvent()
    data class OnRecipientEmail(val recipientEmail: String) : SendPaymentScreenEvent()
    data class OnAmount(val amount: String) : SendPaymentScreenEvent()
    data class OnCurrency(val currency: SupportedCurrency) : SendPaymentScreenEvent()
    data class OnNavigateTo(val navigation: SendPaymentScreenNavigation) : SendPaymentScreenEvent()
    data class OnNarration(val narration: String): SendPaymentScreenEvent()
}

sealed class SendPaymentScreenNavigation {
    object ToTransactionHistory : SendPaymentScreenNavigation()
    data class ToTransactionDetails(val transaction: TransactionResponseModel) :
        SendPaymentScreenNavigation()
}