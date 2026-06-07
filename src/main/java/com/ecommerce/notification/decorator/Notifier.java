package com.ecommerce.notification.decorator;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;
import com.ecommerce.notification.strategy.NotificationStrategy;

/**
 * DECORATOR PATTERN — Component (Base Notifier)
 * Wraps a Strategy and exposes notify().
 * This is the object that Decorators wrap.
 */
public class Notifier {

    private final NotificationStrategy strategy;

    public Notifier(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public SendResult notify(Recipient recipient, Message message) {
        return strategy.send(recipient, message);
    }
}
