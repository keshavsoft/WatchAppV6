package com.example.mobile

import android.util.Log
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService

class WatchMessageListenerService : WearableListenerService() {

    override fun onMessageReceived(messageEvent: MessageEvent) {
        super.onMessageReceived(messageEvent)

        if (messageEvent.path == "/send_sms") {
            val data = String(messageEvent.data)
            Log.d("WATCH_MSG", "Received: $data")

            // Expected format: phone|message
            val parts = data.split("|")
            if (parts.size == 2) {
                val phone = parts[0]
                val message = parts[1]

                SmsSender.sendSms(this, phone, message)
            }
        }
    }
}
