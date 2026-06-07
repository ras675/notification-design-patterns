package com.ecommerce.notification.strategy;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

/**
 * STRATEGY PATTERN — Concrete Strategy
 * Delivers a notification via Email.
 */
public class EmailStrategy implements NotificationStrategy {

    @Override
    public SendResult send(Recipient recipient, Message message) {
        System.out.printf("[EMAIL] To: %s | Subject: %s | Body: %s%n",
                recipient.getEmail(), message.getSubject(), message.getBody());
        return new SendResult("email", "sent", recipient.getEmail());
    }
}
