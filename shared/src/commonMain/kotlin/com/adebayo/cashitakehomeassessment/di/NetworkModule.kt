package com.adebayo.cashitakehomeassessment.di

import com.adebayo.cashitakehomeassessment.data.remote.apiService.CashiPayBackendApiService
import com.adebayo.cashitakehomeassessment.data.remote.apiService.CashiPayBackendApiServiceImpl
import com.adebayo.cashitakehomeassessment.data.repositoryImpl.CashiPayRepositoryImpl
import com.adebayo.cashitakehomeassessment.data.repositoryImpl.TransactionHistoryRepositoryImpl
import com.adebayo.cashitakehomeassessment.domain.repository.TransactionHistoryRepository
import com.adebayo.cashitakehomeassessment.platforms.providesHttpClientEngine
import com.adebayo.cashitakehomeassessment.utils.ApiEndpoints
import com.virtuclair.kointutorial.presentation.ui.cashiProject.domain.repository.CashiPayRepository
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import kotlin.coroutines.CoroutineContext

val cashiPayDataModule = module {
    val ktorHttpClient = HttpClient(providesHttpClientEngine()) {
        install(DefaultRequest) {
            url {
                host = ApiEndpoints.BASE_URL.url
                protocol = URLProtocol.HTTPS
            }
        }

        install(HttpTimeout) {
            socketTimeoutMillis = 60_000
            connectTimeoutMillis = 60_000
            requestTimeoutMillis = 60_000
        }

        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.ALL
        }

        install(ContentNegotiation) {
            json(json = Json {
                ignoreUnknownKeys = true
            })
        }
    }

    single<CashiPayBackendApiService> {
        CashiPayBackendApiServiceImpl(ktorHttpClient)
    }

    single<CashiPayRepository> {
        CashiPayRepositoryImpl(get())
    }

    single<CoroutineContext> {
        Dispatchers.IO
    }

    single<TransactionHistoryRepository> {
        TransactionHistoryRepositoryImpl()
    }
}