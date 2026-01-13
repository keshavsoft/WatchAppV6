package com.example.watchappv6.presentation.ws

import com.example.watchappv6.presentation.model.MessageType
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

object MessageParser {

    fun handle(text: String) {
        try {
            val json = JSONObject(text)
            when (json.getString("type")) {
                "time" -> {
                    val millis = json.getLong("value")
                    val time = SimpleDateFormat(
                        "HH:mm:ss",
                        Locale.getDefault()
                    ).format(Date(millis))

                    WebSocketState.addMessage("🕒 $time", MessageType.SYSTEM) // ✅ correct
                }
                "text" -> {
                    WebSocketState.addMessage(
                        text = "🗨 ${json.getString("value")}",
                        type = MessageType.RECEIVED
                    )
                }
            }
        } catch (e: Exception) {
            WebSocketState.addMessage(
                text = text,
                type = MessageType.RECEIVED
            )
        }
    }
}
