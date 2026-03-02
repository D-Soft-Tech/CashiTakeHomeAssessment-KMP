package com.adebayo.cashitakehomeassessment.presentation.navGraph

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.adebayo.cashitakehomeassessment.presentation.screens.SendPaymentScreen
import com.adebayo.cashitakehomeassessment.presentation.screens.TransactionDetailsScreen
import com.adebayo.cashitakehomeassessment.presentation.screens.TransactionHistoryScreen
import com.adebayo.cashitakehomeassessment.domain.model.TransactionResponseModel
import kotlinx.serialization.json.Json

@Composable
fun TransactionNavGraph(
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = "history"
    ) {

        composable("history") {
            TransactionHistoryScreen(
                onNavigateToSendPaymentScreen = {
                    navController.navigate("send")
                },
                onGoToTransactionDetailsScreen = { transaction ->

                    val json = Uri.encode(
                        Json.encodeToString(transaction)
                    )

                    navController.navigate("details/$json")
                }
            )
        }

        composable("send") {
            SendPaymentScreen(
                onBack = {
                    navController.popBackStack()
                },
                onGoToTransactionDetailsScreen = { transaction ->

                    val json = Uri.encode(
                        Json.encodeToString(transaction)
                    )

                    navController.navigate("details/$json") {
                        popUpTo("history")
                    }
                }
            )
        }

        composable(
            route = "details/{transaction}",
            arguments = listOf(
                navArgument("transaction") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val json =
                backStackEntry.arguments?.getString("transaction") ?: ""

            val transaction =
                Json.decodeFromString<TransactionResponseModel>(
                    Uri.decode(json)
                )

            TransactionDetailsScreen(
                clickedTransaction = transaction,
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}