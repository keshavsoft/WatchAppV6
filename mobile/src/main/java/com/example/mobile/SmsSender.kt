package com.example.mobile

import android.content.Context
import android.telephony.SmsManager
import android.widget.Toast

object SmsSender {

    fun sendSms(context: Context, phone: String, message: String) {
        try {
            SmsManager.getDefault().sendTextMessage(
                phone,
                null,
                message,
                null,
                null
            )
            Toast.makeText(context, "SMS sent from Watch", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(context, "SMS failed: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}
