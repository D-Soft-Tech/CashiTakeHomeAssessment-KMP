package com.adebayo.cashitakehomeassessment.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adebayo.cashitakehomeassessment.R
import com.adebayo.cashitakehomeassessment.domain.model.SupportedCurrency
import com.adebayo.cashitakehomeassessment.presentation.uiUtils.UiUtil.getIcon
import com.adebayo.cashitakehomeassessment.domain.model.PaymentStatus
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel

@Composable
fun TransactionItem(
    transaction: TransactionResponseModel,
    modifier: Modifier = Modifier,
    onViewDetails: (TransactionResponseModel) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,

            ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = modifier
                    .padding(16.dp)
                    .weight(1f)
            ) {
                Text(
                    text = transaction.transactionReference.uppercase(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 18.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.SpaceBetween) {
                    Icon(painter = painterResource(transaction.currency.getIcon()), contentDescription = transaction.currency.fullName, modifier = modifier.size(25.dp))
                    Text(
                        text = transaction.amount,
                        color = Color.Black,
                        modifier = modifier.weight(1f)
                    )
                    Text(
                        modifier = modifier.padding(start = 40.dp),
                        text = transaction.paymentStatus.name.uppercase(),
                        color = if (transaction.paymentStatus == PaymentStatus.SUCCESSFUL) Color(0xFF006400) else Color.Red,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                Text(
                    text = transaction.transactionDateTime,
                    color = Color.Black
                )
            }

            Image(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = stringResource(
                    R.string.view_details
                ),
                modifier = modifier
                    .padding(end = 10.dp)
                    .clickable {
                        onViewDetails.invoke(transaction)
                    }
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun TransactionItemPreview(modifier: Modifier = Modifier) {
    MaterialTheme {
        val transaction = TransactionResponseModel(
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
        TransactionItem(transaction) {

        }
    }
}