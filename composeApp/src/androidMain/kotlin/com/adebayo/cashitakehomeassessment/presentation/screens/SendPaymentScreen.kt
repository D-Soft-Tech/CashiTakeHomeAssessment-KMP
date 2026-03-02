package com.adebayo.cashitakehomeassessment.presentation.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.adebayo.cashitakehomeassessment.presentation.components.SendPaymentScreenContent
import com.adebayo.cashitakehomeassessment.presentation.events.SendPaymentScreenEvent
import com.adebayo.cashitakehomeassessment.presentation.events.SendPaymentScreenNavigation
import com.adebayo.cashitakehomeassessment.presentation.viewModels.SendPaymentViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SendPaymentScreen(
    modifier: Modifier = Modifier,
    viewModel: SendPaymentViewModel = koinViewModel()
) {
    val state by viewModel.sendPaymentState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.navigation.collectLatest {
            when (it) {
                is SendPaymentScreenNavigation.ToTransactionDetails -> {
                    // Navigate to Transaction Details screen
                }

                is SendPaymentScreenNavigation.ToTransactionHistory -> {
                    // Navigate back to Transaction History Screen
                }
            }
        }
    }

    SendPaymentScreenContent(
        state,
        modifier,
        {
            viewModel.onEvent(SendPaymentScreenEvent.OnRecipientEmail(it))
        },
        {
            viewModel.onEvent(SendPaymentScreenEvent.OnAmount(it))
        },
        {
            viewModel.onEvent(SendPaymentScreenEvent.OnCurrency(it))
        },
        {},
        {
            viewModel.onEvent(SendPaymentScreenEvent.OnMakePayment)
        }
    ) {
        viewModel.onEvent(SendPaymentScreenEvent.OnNavigateTo(it))
    }
}