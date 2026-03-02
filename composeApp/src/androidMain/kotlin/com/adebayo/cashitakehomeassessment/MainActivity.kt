package com.adebayo.cashitakehomeassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.adebayo.cashitakehomeassessment.presentation.navGraph.TransactionNavGraph
import com.google.firebase.ktx.Firebase
import com.google.firebase.ktx.initialize

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        Firebase.initialize(this)
        setContent {
            TransactionNavGraph()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}