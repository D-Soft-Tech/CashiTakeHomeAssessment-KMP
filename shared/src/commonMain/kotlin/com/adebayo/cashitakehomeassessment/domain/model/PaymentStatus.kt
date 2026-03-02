package com.adebayo.cashitakehomeassessment.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class PaymentStatus {
    PENDING, PROCESSING, SUCCESSFUL, DECLINED, FAILED, ABORTED
}