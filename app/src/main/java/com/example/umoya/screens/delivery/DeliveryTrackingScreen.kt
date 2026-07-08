package com.example.umoya.screens.delivery

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.PinDrop
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliveryTrackingScreen(navController: NavController) {
    var liters by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    
    val deliveries = remember {
        mutableStateListOf(
            DeliveryStatus("ORD-102", "In Transit", "Water Vendor A", 0.65f, "15 mins"),
            DeliveryStatus("ORD-098", "Delivered", "Water Vendor B", 1.0f, "Completed"),
            DeliveryStatus("ORD-115", "Pending", "Utility Provider X", 0.1f, "1 hour")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Water Delivery") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(text = "Place New Order", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        OutlinedTextField(
                            value = liters,
                            onValueChange = { liters = it },
                            label = { Text("Liters Required") },
                            modifier = Modifier.fillMaxWidth(),
                            leadingIcon = { Icon(Icons.Default.WaterDrop, contentDescription = null) }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = location,
                            onValueChange = { location = it },
                            label = { Text("Delivery Location") },
                            modifier = Modifier.fillMaxWidth(),
                            leadingIcon = { Icon(Icons.Default.PinDrop, contentDescription = null) }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                if (liters.isNotEmpty() && location.isNotEmpty()) {
                                    deliveries.add(0, DeliveryStatus("ORD-${(100..999).random()}", "Pending", "Processing...", 0.05f, "Calculating..."))
                                    liters = ""
                                    location = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Request Delivery")
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Active & Recent Deliveries", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            items(deliveries) { delivery ->
                DeliveryCard(delivery)
            }
        }
    }
}

data class DeliveryStatus(
    val orderId: String, 
    val status: String, 
    val vendor: String,
    val progress: Float, // 0.0 to 1.0
    val eta: String
)

@Composable
fun DeliveryCard(delivery: DeliveryStatus) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (delivery.status == "In Transit") MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocalShipping, 
                        contentDescription = null, 
                        tint = if (delivery.status == "In Transit") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Order: ${delivery.orderId}", fontWeight = FontWeight.Bold)
                }
                Text(
                    text = delivery.status,
                    style = MaterialTheme.typography.labelLarge,
                    color = when (delivery.status) {
                        "Delivered" -> MaterialTheme.colorScheme.primary
                        "In Transit" -> MaterialTheme.colorScheme.secondary
                        else -> MaterialTheme.colorScheme.outline
                    }
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Vendor: ${delivery.vendor}", style = MaterialTheme.typography.bodySmall)
            
            if (delivery.status != "Delivered") {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Estimated Arrival: ${delivery.eta}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { delivery.progress },
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
                )
                Text(
                    text = "${(delivery.progress * 100).toInt()}% towards destination",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}
