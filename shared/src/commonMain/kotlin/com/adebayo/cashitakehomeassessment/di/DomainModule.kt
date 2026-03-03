package com.adebayo.cashitakehomeassessment.di

import com.adebayo.cashitakehomeassessment.domain.DataValidator
import com.adebayo.cashitakehomeassessment.domain.DataValidatorImpl
import com.adebayo.cashitakehomeassessment.domain.usecases.MakePaymentUseCase
import com.adebayo.cashitakehomeassessment.domain.usecases.TransactionHistoryUseCase
import org.koin.dsl.module

val cashiPayDomainModule = module {
    single<MakePaymentUseCase> {
        MakePaymentUseCase(get())
    }
    single<TransactionHistoryUseCase> {
        TransactionHistoryUseCase(get())
    }
    single<DataValidator> { DataValidatorImpl() }
}