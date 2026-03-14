package com.ascendia.scrapy

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun BookCollectionScreen(navController: NavController) {

    Column(Modifier.fillMaxSize().padding(20.dp)) {

        Text("Book Collection Slot", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        Text("Date: 25 Aug 2024")
        Text("Time: 10AM - 12PM")
        Text("Workers Required: 2")

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = {}) { Text("Confirm Booking") }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}
