package com.example.mobile

import android.telephony.SmsManager
import android.util.Log
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService

class PhoneMessageListenerService : WearableListenerService() {

    override fun onMessageReceived(messageEvent: MessageEvent) {
        Log.d("PHONE", "onMessageReceived called")

        if (messageEvent.path == "/send_sms") {

            val data = String(messageEvent.data)
            // format: phone|message
            val parts = data.split("|")

            if (parts.size == 2) {
                val phone = parts[0]
                val message = parts[1]

                sendSms(phone, message)
            }
        }
    }

    private fun sendSms(phone: String, message: String) {
        try {
            val smsManager = SmsManager.getDefault()
            smsManager.sendTextMessage(phone, null, message, null, null)
            Log.d("PHONE_SMS", "SMS sent to $phone")
        } catch (e: Exception) {
            Log.e("PHONE_SMS", "SMS failed", e)
        }
    }
}
