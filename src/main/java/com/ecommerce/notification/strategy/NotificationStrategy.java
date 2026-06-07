package com.ecommerce.notification.strategy;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

/**
 * STRATEGY PATTERN — Interface
 * Defines the interchangeable algorithm for delivering a notification.
 * Each concrete strategy encapsulates one delivery channel.
 */
public interface NotificationStrategy {
    SendResult send(Recipient recipient, Message message);
}
