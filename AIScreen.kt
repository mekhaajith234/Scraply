package com.ascendia.scrapy



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AIScreen(navController: NavController) {

    Column(Modifier.fillMaxSize().padding(20.dp)) {

        Text("AI Evaluate Scrap", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        Text("Material: Mixed Metal")
        Text("Estimated Value: ₹550 - ₹700")

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = {}) { Text("Book Dealer Pickup") }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}