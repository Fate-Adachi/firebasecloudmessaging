package com.example.firebasecloudmessaging

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM_DEBUG", "Nuevo Token: $token")
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        // Si el mensaje trae una notificación
        remoteMessage.notification?.let {
            Log.d("FCM_DEBUG", "Mensaje recibido: ${it.title} - ${it.body}")
        }
    }
}