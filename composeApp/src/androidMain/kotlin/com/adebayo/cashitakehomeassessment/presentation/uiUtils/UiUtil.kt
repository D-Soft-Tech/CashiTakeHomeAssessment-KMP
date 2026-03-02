package com.adebayo.cashitakehomeassessment.presentation.uiUtils

import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.SendPaymentScreenModel
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.model.MakePaymentRequestModel

object UiUtil {
    fun SupportedCurrency.getIcon(): Int = when (this) {
        SupportedCurrency.USD -> R.drawable.money_usd
        SupportedCurrency.EUR -> R.drawable.money_euro
        SupportedCurrency.GBP -> R.drawable.money_gbp
        SupportedCurrency.JPY -> R.drawable.money_jpy
        SupportedCurrency.CAD -> R.drawable.money_cad
        SupportedCurrency.AUD -> R.drawable.money_aud
        SupportedCurrency.CHF -> R.drawable.money_chf
        SupportedCurrency.NGN -> R.drawable.money_naira
        SupportedCurrency.SDG -> R.drawable.money_sdg
        SupportedCurrency.CNY -> R.drawable.money_jpy
        SupportedCurrency.INR -> R.drawable.money_inr
    }

    fun SendPaymentScreenModel.toMakePaymentModel(): MakePaymentRequestModel =
        MakePaymentRequestModel(
            amount, currency.name, recipientEmail, narration ?: "MoneyTransfer"
        )
}