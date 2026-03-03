package com.adebayo.cashitakehomeassessment.domain

import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.utils.AppUtils

class DataValidatorImpl : DataValidator {
    override fun isEmailValid(recipientEmail: String): Boolean =
        AppUtils.isValidEmail(recipientEmail)

    override fun isAmountValid(amount: String): Boolean =
        AppUtils.isAmountValid(amount.toDouble().toInt())

    override fun isCurrencySupported(selectedCurrency: SupportedCurrency): Boolean =
        AppUtils.isSupportedCurrency(selectedCurrency)
}