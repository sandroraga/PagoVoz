package com.pagovoz.notifications

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class PaymentNotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        if (sbn == null) return
        val packageName = sbn.packageName ?: return

        // TODO: Filtrar solo notificaciones de Yape
        // TODO: Extraer texto y pasarlo al parser modular
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        // No implementado: no necesitamos lógica de borrado por ahora
    }
}
