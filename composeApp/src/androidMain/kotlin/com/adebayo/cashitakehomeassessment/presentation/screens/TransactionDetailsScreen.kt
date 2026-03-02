package com.adebayo.cashitakehomeassessment.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adebayo.cashitakehomeassessment.presentation.components.TransactionDetailsScreenContent
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel

@Composable
fun TransactionDetailsScreen(
    modifier: Modifier = Modifier,
    clickedTransaction: TransactionResponseModel,
    onBackClicked: () -> Unit
) {
    TransactionDetailsScreenContent(clickedTransaction, modifier) {
        onBackClicked.invoke()
    }
}