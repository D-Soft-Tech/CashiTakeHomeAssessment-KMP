package com.adebayo.cashitakehomeassessment.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.adebayo.cashitakehomeassessment.presentation.components.TransactionHistoryScreenContent
import com.adebayo.cashitakehomeassessment.presentation.events.TransactionHistoryScreenEvent
import com.adebayo.cashitakehomeassessment.presentation.viewModels.FetchTransactionHistoryViewModel
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun TransactionHistoryScreen(
    modifier: Modifier = Modifier,
    viewModel: FetchTransactionHistoryViewModel = koinViewModel(),
    onNavigateToSendPaymentScreen: () -> Unit,
    onGoToTransactionDetailsScreen: (TransactionResponseModel) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.event.collectLatest {
            when (it) {
                is TransactionHistoryScreenEvent.OnTransactionClicked -> {
                    onGoToTransactionDetailsScreen.invoke(it.clickedTransaction)
                }

                is TransactionHistoryScreenEvent.OnNavigateToSendNewPayment -> {
                    onNavigateToSendPaymentScreen.invoke()
                }
            }
        }
    }

    TransactionHistoryScreenContent(state, modifier) {
        viewModel.onEvent(it)
    }
}