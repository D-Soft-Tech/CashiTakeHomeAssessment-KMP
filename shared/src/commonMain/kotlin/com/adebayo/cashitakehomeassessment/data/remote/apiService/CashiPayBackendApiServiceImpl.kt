package com.adebayo.cashitakehomeassessment.data.remote.apiService

import com.adebayo.cashitakehomeassessment.data.dtos.MakePaymentRequestDTO
import com.adebayo.cashitakehomeassessment.data.dtos.TransactionResponseDTO
import com.adebayo.cashitakehomeassessment.utils.ApiEndpoints
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.path
import io.ktor.http.ContentType
import io.ktor.http.contentType

class CashiPayBackendApiServiceImpl(
    private val httpClient: HttpClient
) : CashiPayBackendApiService {
    override suspend fun makePayment(makePaymentRequestDTO: MakePaymentRequestDTO): TransactionResponseDTO =
        httpClient.post {
            url {
                path(ApiEndpoints.MAKE_PAYMENT.url)
            }
            contentType(ContentType.Application.Json)
            setBody(makePaymentRequestDTO)
        }.body<TransactionResponseDTO>()
}