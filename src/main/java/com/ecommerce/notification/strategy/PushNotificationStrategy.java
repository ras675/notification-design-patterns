package com.ecommerce.notification.strategy;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

/**
 * STRATEGY PATTERN — Concrete Strategy
 * Delivers a notification via Push Notification to a device token.
 */
public class PushNotificationStrategy implements NotificationStrategy {

    @Override
    public SendResult send(Recipient recipient, Message message) {
        System.out.printf("[PUSH] To device: %s | Title: %s | Body: %s%n",
                recipient.getDeviceToken(), message.getSubject(), message.getBody());
        return new SendResult("push", "sent", recipient.getDeviceToken());
    }
}
