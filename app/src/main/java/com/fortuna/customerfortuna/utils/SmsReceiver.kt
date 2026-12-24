package com.fortuna.customerfortuna.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.CommonStatusCodes
import com.google.android.gms.common.api.Status

/**
 * Receiver que escucha el broadcast de Google Play Services cuando llega un SMS.
 */
class SmsReceiver(
    private val onSmsReceived: (String) -> Unit
) : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent?) {
        if (SmsRetriever.SMS_RETRIEVED_ACTION == intent?.action) {
            val extras = intent.extras
            val status = extras?.get(SmsRetriever.EXTRA_STATUS) as? Status

            when (status?.statusCode) {
                CommonStatusCodes.SUCCESS -> {
                    // Se obtiene el mensaje completo del SMS
                    val message = extras.get(SmsRetriever.EXTRA_SMS_MESSAGE) as? String

                    // Extraemos los 6 dígitos del código (ajusta si tu código es de 4 o 5)
                    val otpCode = message?.let {
                        Regex("\\d{6}").find(it)?.value
                    }

                    if (otpCode != null) {
                        onSmsReceived(otpCode)
                    }
                }
                CommonStatusCodes.TIMEOUT -> {
                    // El tiempo de espera (5 min) expiró, puedes manejarlo si es necesario
                }
            }
        }
    }
}