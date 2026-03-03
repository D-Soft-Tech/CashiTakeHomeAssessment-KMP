package com.adebayo.cashitakehomeassessment.utils

import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppUtilsTest {

    @Test
    fun testIsValidEmail() {
        assertTrue(AppUtils.isValidEmail("test@example.com"))
        assertTrue(AppUtils.isValidEmail("user.name@domain.co.uk"))
        assertFalse(AppUtils.isValidEmail("invalid-email"))
        assertFalse(AppUtils.isValidEmail("test@.com"))
        assertFalse(AppUtils.isValidEmail("@example.com"))
        assertFalse(AppUtils.isValidEmail("test@example"))
    }

    @Test
    fun testIsAmountValid() {
        assertTrue(AppUtils.isAmountValid(100))
        assertTrue(AppUtils.isAmountValid(1))
        assertFalse(AppUtils.isAmountValid(0))
        assertFalse(AppUtils.isAmountValid(-50))
    }

    @Test
    fun testIsSupportedCurrency() {
        assertTrue(AppUtils.isSupportedCurrency(SupportedCurrency.USD))
        assertTrue(AppUtils.isSupportedCurrency(SupportedCurrency.EUR))
        assertFalse(AppUtils.isSupportedCurrency(SupportedCurrency.NGN))
        assertFalse(AppUtils.isSupportedCurrency(SupportedCurrency.GBP))
    }
}
