package com.adebayo.cashitakehomeassessment.platforms

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin

class IOSHttpClientEngineProvider : HttpClientEngineProvider {
    override val httpClientEngine: HttpClientEngine = Darwin.create()
}

actual fun providesHttpClientEngine(): HttpClientEngine =
    IOSHttpClientEngineProvider().httpClientEngine