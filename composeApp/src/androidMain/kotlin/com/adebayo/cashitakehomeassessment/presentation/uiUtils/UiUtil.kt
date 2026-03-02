package com.adebayo.cashitakehomeassessment.presentation.uiUtils

import android.os.Build
import androidx.annotation.RequiresApi
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.SendPaymentScreenModel
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.domain.model.MakePaymentRequestModel
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object UiUtil {
    fun SupportedCurrency.getIcon(): Int = when (this) {
        SupportedCurrency.USD -> R.drawable.money_usd
        SupportedCurrency.EUR -> R.drawable.money_euro
        SupportedCurrency.GBP -> R.drawable.money_gbp
        SupportedCurrency.JPY -> R.drawable.money_jpy
        SupportedCurrency.CAD -> R.drawable.money_cad
        SupportedCurrency.AUD -> R.drawable.money_aud
        SupportedCurrency.CHF -> R.drawable.money_chf
        SupportedCurrency.NGN -> R.drawable.money_naira
        SupportedCurrency.SDG -> R.drawable.money_sdg
        SupportedCurrency.CNY -> R.drawable.money_jpy
        SupportedCurrency.INR -> R.drawable.money_inr
    }

    fun SendPaymentScreenModel.toMakePaymentModel(): MakePaymentRequestModel =
        MakePaymentRequestModel(
            amount, currency.name, recipientEmail, narration ?: "MoneyTransfer"
        )

    @RequiresApi(Build.VERSION_CODES.O)
    fun convertTransactionDateTime(input: String): String {
        val inputFormatter = DateTimeFormatter.ofPattern(
            "MMMM d, yyyy 'at' h:mm:ss a 'UTC'X",
            Locale.ENGLISH
        )

        val outputFormatter = DateTimeFormatter.ofPattern(
            "yyyy-MM-dd hh:mm ss a",
            Locale.ENGLISH
        )

        val dateTime = ZonedDateTime.parse(input, inputFormatter)

        return dateTime.format(outputFormatter)
    }
}