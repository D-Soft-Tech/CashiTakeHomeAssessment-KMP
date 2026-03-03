package com.adebayo.cashitakehomeassessment.utils

import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency

object AppUtils {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")
    fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email)
    fun isAmountValid(amount: Int): Boolean = amount > 0
    fun isSupportedCurrency(selectedCurrency: SupportedCurrency): Boolean =
        (selectedCurrency == SupportedCurrency.USD || selectedCurrency == SupportedCurrency.EUR)
}