package com.adebayo.cashitakehomeassessment.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.NavigateBefore
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.presentation.events.SendPaymentScreenNavigation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionHistoryContent(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.cashi_pay),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.NavigateBefore,
                        contentDescription = stringResource(R.string.go_back_to_transaction_history),
                        modifier = modifier
                            .size(50.dp)
                            .clickable {
                                onNavigation.invoke(SendPaymentScreenNavigation.ToTransactionHistory)
                            }
                    )
                }
            )
        }
    ) { paddingValues ->
        MaterialTheme {
        }
    }
}