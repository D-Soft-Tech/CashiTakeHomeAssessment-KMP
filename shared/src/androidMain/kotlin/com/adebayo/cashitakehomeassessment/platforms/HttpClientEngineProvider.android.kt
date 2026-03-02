package com.adebayo.cashitakehomeassessment.platforms

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.cio.CIO

class AndroidHttpClientEngineProvider:
    HttpClientEngineProvider {
    override val httpClientEngine: HttpClientEngine = CIO.create()
}

actual fun providesHttpClientEngine(): HttpClientEngine = AndroidHttpClientEngineProvider().httpClientEngine