package com.adebayo.cashitakehomeassessment.domain

import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency

interface DataValidator {
    fun isEmailValid(recipientEmail: String): Boolean
    fun isAmountValid(amount: String): Boolean
    fun isCurrencySupported(selectedCurrency: SupportedCurrency): Boolean
}