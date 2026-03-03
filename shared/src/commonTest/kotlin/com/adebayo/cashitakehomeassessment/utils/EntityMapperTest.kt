package com.adebayo.cashitakehomeassessment.utils

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.domain.model.PaymentStatus
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.utils.EntityMapper.toModel
import kotlin.test.Test
import kotlin.test.assertEquals

class EntityMapperTest {

    @Test
    fun testTransactionResponseDTOToModelMapping() {
        val dto = TransactionResponseDTO(
            transactionAmount = 100.0,
            currency = "USD",
            paymentStatus = "SUCCESSFUL",
            recipientEmail = "test@example.com",
            requestTime = "2023-10-27T10:00:00",
            responseMessage = "Approved",
            transactionDateTime = "2023-10-27T10:00:05",
            transactionReference = "REF123",
            narration = "Test payment"
        )

        val model = dto.toModel()

        assertEquals("100.0", model.amount)
        assertEquals(SupportedCurrency.USD, model.currency)
        assertEquals(PaymentStatus.SUCCESSFUL, model.paymentStatus)
        assertEquals("test@example.com", model.recipientEmail)
        assertEquals("2023-10-27T10:00:00", model.requestDateTime)
        assertEquals("Approved", model.responseMessage)
        assertEquals("2023-10-27T10:00:05", model.transactionDateTime)
        assertEquals("REF123", model.transactionReference)
        assertEquals("Test payment", model.narration)
    }

    @Test
    fun testToPaymentStatusFallback() {
        val dto = TransactionResponseDTO(
            paymentStatus = "UNKNOWN_STATUS"
        )
        val model = dto.toModel()
        assertEquals(PaymentStatus.PENDING, model.paymentStatus)
    }
}
