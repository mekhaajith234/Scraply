package com.ascendia.scrapy

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun CompareDealerScreen(navController: NavController) {

    Column(Modifier.fillMaxSize().padding(20.dp)) {

        Text("Compare Dealer Rates", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        Card { Column(Modifier.padding(16.dp)) {
            Text("Green Scrap Mart")
            Text("₹32/kg")
        }}

        Spacer(modifier = Modifier.height(12.dp))

        Card { Column(Modifier.padding(16.dp)) {
            Text("Metro Recyclers")
            Text("₹30/kg")
        }}

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}

