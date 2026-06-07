package com.ecommerce.notification.decorator;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

/**
 * DECORATOR PATTERN — Concrete Decorator
 * Retries notify() up to maxRetries times on RuntimeException.
 */
public class RetryDecorator extends NotifierDecorator {

    private final int maxRetries;

    public RetryDecorator(Notifier notifier, int maxRetries) {
        super(notifier);
        this.maxRetries = maxRetries;
    }

    @Override
    public SendResult notify(Recipient recipient, Message message) {
        RuntimeException lastException = null;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                return super.notify(recipient, message);
            } catch (RuntimeException e) {
                lastException = e;
                System.out.printf("[RETRY] Attempt %d/%d failed: %s%n",
                        attempt, maxRetries, e.getMessage());
            }
        }

        throw new RuntimeException(
            "All " + maxRetries + " attempts failed. Last error: " + lastException.getMessage(),
            lastException
        );
    }
}
