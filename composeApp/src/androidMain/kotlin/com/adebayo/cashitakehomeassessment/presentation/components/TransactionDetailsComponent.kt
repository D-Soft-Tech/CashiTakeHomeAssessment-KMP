package com.adebayo.cashitakehomeassessment.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.domain.model.PaymentStatus
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel

@Composable
fun StatusChip(status: PaymentStatus, modifier: Modifier = Modifier) {

    val backgroundColor = when (status) {
        PaymentStatus.SUCCESSFUL -> Color(0xFF1B5E20)   // Deep green
        PaymentStatus.PENDING -> Color(0xFFF57F17)   // Amber
        else -> Color(0xFFB71C1C)    // Deep red
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor.copy(alpha = 0.15f))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = status.name,
            color = backgroundColor,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun TransactionDetailItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(vertical = 8.dp)) {

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )

        Spacer(modifier = modifier.height(4.dp))

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )

        Divider(modifier = modifier.padding(top = 12.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionDetailsScreenContent(
    transaction: TransactionResponseModel,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.transaction_details))
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.go_back_to_transaction_history)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { innerPadding ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // Amount Section
            Text(
                text = "${transaction.currency} ${transaction.amount}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = modifier.height(8.dp))

            StatusChip(status = transaction.paymentStatus)

            Spacer(modifier = modifier.height(24.dp))

            TransactionDetailItem("Recipient Email", transaction.recipientEmail)
            TransactionDetailItem("Transaction Reference", transaction.transactionReference)
            TransactionDetailItem("Narration", transaction.narration)
            TransactionDetailItem("Request Date", transaction.requestDateTime)
            TransactionDetailItem("Transaction Date", transaction.transactionDateTime)
            TransactionDetailItem("Response Message", transaction.responseMessage)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun TransactionDetailsScreenPreview(modifier: Modifier = Modifier) {
    MaterialTheme {
        val clickedTransaction = TransactionResponseModel(
            "6000.00",
            SupportedCurrency.USD,
            PaymentStatus.SUCCESSFUL,
            "oloyedeadebayoolawale@gmail.com",
            "2026-02-28 05:42 26 pm",
            "Approved Successfully",
            "2026-02-28 05:42 36 pm",
            "01ab234cd",
            "Transaction from iOS app"
        )
        TransactionDetailsScreenContent(
            clickedTransaction, modifier
        ) {

        }
    }
}