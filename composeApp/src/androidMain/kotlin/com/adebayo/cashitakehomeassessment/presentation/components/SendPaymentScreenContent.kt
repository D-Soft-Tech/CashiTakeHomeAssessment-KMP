package com.adebayo.cashitakehomeassessment.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.PaymentStatus
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.presentation.events.SendPaymentScreenNavigation
import com.adebayo.cashitakehomeassessment.presentation.states.SendPaymentUIState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SendPaymentScreenContent(
    sendPaymentUIState: SendPaymentUIState,
    modifier: Modifier = Modifier,
    onRecipientEmailChanged: (String) -> Unit,
    onAmountChanged: (String) -> Unit,
    onCurrencySelected: (SupportedCurrency) -> Unit,
    onNarrationChanged: (String) -> Unit,
    onSubmitPaymentClicked: () -> Unit,
    onNavigation: (SendPaymentScreenNavigation) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.cashi_pay),
                    )
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.go_back_to_transaction_history),
                        modifier = modifier
                            .size(50.dp)
                            .clickable {
                                onNavigation.invoke(SendPaymentScreenNavigation.ToTransactionHistory)
                            }
                    )
                },

                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { paddingValues ->
        MaterialTheme {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(
                        rememberScrollState()
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = null,
                            modifier = modifier.size(48.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = modifier.width(20.dp))
                        Text(
                            text = stringResource(R.string.send_money_instantly),
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                }

                Spacer(modifier.height(20.dp))

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    ),
                    modifier = modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        AppTextInputField(
                            sendPaymentUIState.data.recipientEmail,
                            stringResource(R.string.recipient_email),
                            Icons.Default.Email,
                            modifier,
                            KeyboardType.Email
                        ) {
                            onRecipientEmailChanged.invoke(it)
                        }

                        Spacer(modifier.height(20.dp))

                        AppTextInputField(
                            sendPaymentUIState.data.amount,
                            stringResource(R.string.amount),
                            Icons.Default.MonetizationOn,
                            modifier,
                            KeyboardType.Number
                        ) {
                            onAmountChanged.invoke(it)
                        }

                        Spacer(modifier.height(20.dp))

                        AppTextInputField(
                            sendPaymentUIState.data.narration ?: "",
                            stringResource(R.string.narration_optional),
                            Icons.AutoMirrored.Filled.Notes,
                            modifier,
                            KeyboardType.Text
                        ) {
                            onNarrationChanged.invoke(it)
                        }

                        Spacer(modifier.height(20.dp))

                        SelectCurrencyDropdown(modifier, sendPaymentUIState.data.currency) {
                            onCurrencySelected.invoke(it)
                        }
                    }
                }

                Spacer(modifier = modifier.height(30.dp))

                Button(
                    onClick = {
                        onSubmitPaymentClicked.invoke()
                    },
                    enabled = sendPaymentUIState.data.amount.isNotEmpty() && sendPaymentUIState.data.recipientEmail.isNotEmpty() && !sendPaymentUIState.isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    if (sendPaymentUIState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Icon(Icons.Default.Send, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(stringResource(R.string.send_payment))
                    }
                }

                Spacer(
                    modifier
                        .height(20.dp)
                        .weight(1f)
                )
                sendPaymentUIState.data.transactionResponse?.let {
                    if (it.paymentStatus == PaymentStatus.SUCCESSFUL && sendPaymentUIState.error.isNullOrBlank()) {
                        TransactionResponseToast(true, it.responseMessage, modifier)
                        onNavigation.invoke(SendPaymentScreenNavigation.ToTransactionDetails(it))
                    } else {
                        TransactionResponseToast(
                            false,
                            sendPaymentUIState.error
                                ?: stringResource(R.string.an_unexpected_error),
                            modifier
                        )
                    }
                } ?: run {
                    if(sendPaymentUIState.error != null) {
                        TransactionResponseToast(
                            false,
                            sendPaymentUIState.error,
                            modifier
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionResponseToast(
    isSuccessful: Boolean,
    transactionResponseMessage: String,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isSuccessful)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = 55.dp)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                if (isSuccessful) Icons.Default.CheckCircle else Icons.Default.Error,
                contentDescription = null,
                tint = if (isSuccessful)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = transactionResponseMessage, // message.text,
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SendPaymentScreenPreview(modifier: Modifier = Modifier) {
    var state by remember { mutableStateOf(SendPaymentUIState()) }

    SendPaymentScreenContent(
        state, modifier,
        {
            state = state.copy(data = state.data.copy(recipientEmail = it))
        },
        {
            state = state.copy(data = state.data.copy(amount = it))
        },
        {
            state = state.copy(data = state.data.copy(currency = it))
        },
        {},
        {}
    ) {

    }
}