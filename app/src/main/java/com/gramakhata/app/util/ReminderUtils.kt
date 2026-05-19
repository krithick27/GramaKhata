package com.gramakhata.app.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object ReminderUtils {
    fun buildMessage(template: String, customerName: String, shopName: String, amount: String): String =
        template
            .replace("{name}", customerName)
            .replace("{shop}", shopName)
            .replace("{amount}", amount)

    fun sendSmsReminder(context: Context, phone: String, message: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("smsto:$phone")
            putExtra("sms_body", message)
        }
        context.startActivity(intent)
    }

    fun sendWhatsAppReminder(context: Context, phone: String, message: String) {
        val cleanedPhone = phone.filter { it.isDigit() }
        val uri = Uri.parse("https://wa.me/91$cleanedPhone?text=${Uri.encode(message)}")
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            setPackage("com.whatsapp")
        }
        if (intent.resolveActivity(context.packageManager) != null) {
            context.startActivity(intent)
        } else {
            Toast.makeText(
                context,
                "WhatsApp is not installed. Please use SMS reminder.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
