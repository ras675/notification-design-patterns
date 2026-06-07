package com.ecommerce.notification.decorator;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

import java.time.Instant;

/**
 * DECORATOR PATTERN — Concrete Decorator
 * Adds timestamped logging before and after every notify() call.
 */
public class LoggingDecorator extends NotifierDecorator {

    public LoggingDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public SendResult notify(Recipient recipient, Message message) {
        String timestamp = Instant.now().toString();
        System.out.printf("[LOG %s] Sending \"%s\" to %s%n",
                timestamp, message.getSubject(), recipient.getName());

        SendResult result = super.notify(recipient, message);

        System.out.printf("[LOG %s] Result: %s%n", timestamp, result);
        return result;
    }
}
