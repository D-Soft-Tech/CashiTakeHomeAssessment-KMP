package com.adebayo.cashitakehomeassessment.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.presentation.events.TransactionHistoryScreenEvent
import com.adebayo.cashitakehomeassessment.presentation.states.TransactionHistoryUIState
import com.adebayo.cashitakehomeassessment.domain.model.PaymentStatus
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionHistoryScreenContent(
    state: TransactionHistoryUIState,
    modifier: Modifier = Modifier,
    onEvent: (TransactionHistoryScreenEvent) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.transaction_history),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        },
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = modifier
                        .size(35.dp)
                        .clickable {
                            onEvent.invoke(TransactionHistoryScreenEvent.OnNavigateToSendNewPayment)
                        }
                )
                Text(
                    stringResource(R.string.send),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 14.sp
                )
            }
        }
    ) { paddingValues ->

        MaterialTheme {
            Column{
                when {
                    state.isLoading -> {
                        Column(
                            modifier = modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator()
                            Text(stringResource(R.string.fetching_records))
                        }
                    }

                    state.error != null -> {
                        Column(
                            modifier = modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(state.error)
                        }
                    }

                    (state.data.isEmpty()) -> {
                        Column(
                            modifier = modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(stringResource(R.string.no_record_found))
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                                .padding(2.dp)
                        ) {
                            items(state.data) { item ->
                                TransactionItem(item, modifier) {
                                    onEvent.invoke(
                                        TransactionHistoryScreenEvent.OnTransactionClicked(
                                            it
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
@Preview(showBackground = true)
fun TransactionHistoryScreenContentPreview(modifier: Modifier = Modifier) {
    MaterialTheme {
        TransactionHistoryScreenContent(
            TransactionHistoryUIState(
                isLoading = false, error = null,
                listOf(
                    TransactionResponseModel(
                        "6000.00",
                        SupportedCurrency.USD,
                        PaymentStatus.SUCCESSFUL,
                        "oloyedeadebayoolawale@gmail.com",
                        "2026-02-28 05:42 26 pm",
                        "Approved Successfully",
                        "2026-02-28 05:42 36 pm",
                        "01ab234cd",
                        "Transaction from iOS app"
                    ),
                    TransactionResponseModel(
                        "10,000.00",
                        SupportedCurrency.USD,
                        PaymentStatus.SUCCESSFUL,
                        "oloyedeadebayoolawale@gmail.com",
                        "2026-02-28 05:42 26 pm",
                        "Approved Successfully",
                        "2026-02-28 05:42 36 pm",
                        "0187234cd",
                        "Transaction from iOS app"
                    ),
                    TransactionResponseModel(
                        "6000.00",
                        SupportedCurrency.USD,
                        PaymentStatus.SUCCESSFUL,
                        "oloyedeadebayoolawale@gmail.com",
                        "2026-02-28 05:42 26 pm",
                        "Approved Successfully",
                        "2026-02-28 05:42 36 pm",
                        "0134234cd",
                        "Transaction from iOS app"
                    )
                )
            )
        ) {

        }
    }
}