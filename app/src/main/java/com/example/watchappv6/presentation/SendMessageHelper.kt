package com.example.watchappv5.presentation

import android.content.Context
import com.google.android.gms.wearable.Wearable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

fun sendSmsToPhone(
    context: Context,
    phone: String,
    message: String
) {
    val payload = "$phone|$message".toByteArray()

    CoroutineScope(Dispatchers.IO).launch {
        val nodes = Wearable.getNodeClient(context)
            .connectedNodes
            .await()

        for (node in nodes) {
            Wearable.getMessageClient(context)
                .sendMessage(
                    node.id,
                    "/send_sms",
                    payload
                )
        }
    }
}
