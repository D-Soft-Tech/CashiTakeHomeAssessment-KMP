package com.adebayo.cashitakehomeassessment.utils

import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class TransactionParsingTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun testParseTransactionResponse() {
        val jsonString = """
            {
                "transactionAmount": 150.0,
                "currency": "EUR",
                "paymentStatus": "SUCCESSFUL",
                "recipientEmail": "recipient@example.com",
                "requestTime": "2023-10-27T12:00:00",
                "responseMessage": "Success",
                "transactionDateTime": "2023-10-27T12:00:10",
                "transactionReference": "TXN987654",
                "narration": "Dinner payment"
            }
        """.trimIndent()

        val dto = json.decodeFromString<TransactionResponseDTO>(jsonString)

        assertEquals(150.0, dto.transactionAmount)
        assertEquals("EUR", dto.currency)
        assertEquals("SUCCESSFUL", dto.paymentStatus)
        assertEquals("recipient@example.com", dto.recipientEmail)
        assertEquals("TXN987654", dto.transactionReference)
    }

    @Test
    fun testParseTransactionResponseWithMissingOptionalFields() {
        val jsonString = """
            {
                "transactionAmount": 50.0,
                "currency": "USD",
                "paymentStatus": "FAILED",
                "recipientEmail": "fail@example.com",
                "responseMessage": "Declined",
                "transactionDateTime": "2023-10-27T12:05:00",
                "transactionReference": "TXN000"
            }
        """.trimIndent()

        val dto = json.decodeFromString<TransactionResponseDTO>(jsonString)

        assertEquals(50.0, dto.transactionAmount)
        assertEquals("", dto.requestTime) // Default value in DTO is ""
        assertEquals(null, dto.narration) // Wait, let me check DTO default for narration
    }
}
