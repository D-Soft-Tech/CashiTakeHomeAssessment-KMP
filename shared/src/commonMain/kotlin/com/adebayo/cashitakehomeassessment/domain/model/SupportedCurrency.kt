package com.adebayo.cashitakehomeassessment.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class SupportedCurrency(val fullName: String) {
    USD("US Dollar"),
    EUR("Euro"),
    GBP("Great British Pound"),
    JPY("Japanese Yen"),
    CAD("Canadian Dollar"),
    AUD("Australian Dollar"),
    CHF("Swiss Franc"),
    NGN("Nigerian Naira"),
    SDG("Sudanese Pound"),
    CNY("Chinese Yuan"),
    INR("Indian Rupee");
}