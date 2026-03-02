package com.adebayo.cashitakehomeassessment

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform