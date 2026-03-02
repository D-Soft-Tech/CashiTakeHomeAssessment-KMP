package com.adebayo.cashitakehomeassessment

import android.app.Application
import com.adebayo.cashitakehomeassessment.di.cashiPayDataModule
import com.adebayo.cashitakehomeassessment.di.cashiPayDomainModule
import com.adebayo.cashitakehomeassessment.di.cashiPayUiModule
import org.koin.core.context.startKoin

class CashiPayApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            modules(
                cashiPayDataModule, cashiPayDomainModule, cashiPayUiModule
            )
        }
    }
}