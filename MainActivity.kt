package com.ascendia.scrapy

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Scrapy Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { navController.navigate("compare") }) {
            Text("Compare Dealers")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { navController.navigate("book") }) {
            Text("Book Collection")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { navController.navigate("ai") }) {
            Text("AI Scrap Detection")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { navController.navigate("antique") }) {
            Text("Antique Exchange")
        }

    }
}