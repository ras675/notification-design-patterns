package com.ecommerce.notification.strategy;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

/**
 * STRATEGY PATTERN — Concrete Strategy
 * Delivers a notification via SMS (body truncated to 160 chars).
 */
public class SMSStrategy implements NotificationStrategy {

    private static final int SMS_LIMIT = 160;

    @Override
    public SendResult send(Recipient recipient, Message message) {
        String body = message.getBody();
        if (body.length() > SMS_LIMIT) {
            body = body.substring(0, SMS_LIMIT);
        }
        System.out.printf("[SMS] To: %s | Message: %s%n", recipient.getPhone(), body);
        return new SendResult("sms", "sent", recipient.getPhone());
    }
}
