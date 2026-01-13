package com.example.watchappv5.presentation

import android.util.Log
import androidx.compose.runtime.*
import androidx.wear.compose.material.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.wearable.Wearable

@Composable
fun SendMessageScreen() {
    val context = LocalContext.current

    var phone by remember { mutableStateOf("8143779221") }
    var message by remember { mutableStateOf("Hello from Watch") }

    fun sendToPhone() {
        val payload = "$phone|$message".toByteArray()

        Wearable.getNodeClient(context).connectedNodes
            .addOnSuccessListener { nodes ->
                nodes.forEach { node ->
                    Wearable.getMessageClient(context)
                        .sendMessage(
                            node.id,
                            "/send_sms",
                            payload
                        )
                        .addOnSuccessListener {
                            Log.d("WATCH", "Message sent to phone")
                        }
                        .addOnFailureListener {
                            Log.e("WATCH", "Failed: ${it.message}")
                        }
                }
            }
    }

    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        item {
            Text("Send SMS via Phone", modifier = Modifier.padding(8.dp))
        }

        item {
            Chip(
                label = { Text("Phone: $phone") },
                onClick = { /* later remote input */ }
            )
        }

        item {
            Chip(
                label = { Text("Msg: $message") },
                onClick = { /* later remote input */ }
            )
        }

        item {
            Chip(
                label = { Text("SEND") },
                onClick = { sendToPhone() }
            )
        }
    }
}
