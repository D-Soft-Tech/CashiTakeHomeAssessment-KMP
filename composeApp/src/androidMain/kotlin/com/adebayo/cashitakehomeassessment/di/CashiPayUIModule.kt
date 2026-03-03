package com.adebayo.cashitakehomeassessment.di

import com.adebayo.cashitakehomeassessment.presentation.viewModels.FetchTransactionHistoryViewModel
import com.adebayo.cashitakehomeassessment.presentation.viewModels.SendPaymentViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val cashiPayUiModule = module {
    viewModel {
        SendPaymentViewModel(get(), get(), get())
    }
    viewModel {
        FetchTransactionHistoryViewModel(get(), get())
    }
}