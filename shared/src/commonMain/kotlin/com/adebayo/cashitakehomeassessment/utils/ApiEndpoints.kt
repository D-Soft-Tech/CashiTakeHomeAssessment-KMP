package com.adebayo.cashitakehomeassessment.utils

enum class ApiEndpoints(val url: String) {
    BASE_URL("https://cashitakehomeassessment-backend.onrender.com"),
    MAKE_PAYMENT("/payments"),
    FIRESTORE_PAYMENT_COLLECTION_PATH("PaymentTransaction")
}