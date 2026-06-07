package com.ecommerce.notification.decorator;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * DECORATOR PATTERN — Concrete Decorator
 * Blocks notify() if a recipient exceeds maxPerMinute sends within 60 seconds.
 */
public class RateLimitDecorator extends NotifierDecorator {

    private final int maxPerMinute;
    private final Map<String, List<Long>> sentLog = new HashMap<>();

    public RateLimitDecorator(Notifier notifier, int maxPerMinute) {
        super(notifier);
        this.maxPerMinute = maxPerMinute;
    }

    @Override
    public SendResult notify(Recipient recipient, Message message) {
        String key = resolveKey(recipient);
        long now   = System.currentTimeMillis();
        long windowStart = now - 60_000L;

        // Keep only timestamps within the last minute
        sentLog.putIfAbsent(key, new ArrayList<>());
        sentLog.get(key).removeIf(t -> t <= windowStart);

        if (sentLog.get(key).size() >= maxPerMinute) {
            System.out.printf("[RATE LIMIT] Blocked notification to %s (limit: %d/min)%n",
                    key, maxPerMinute);
            return new SendResult("blocked", "rate_limited", key);
        }

        sentLog.get(key).add(now);
        return super.notify(recipient, message);
    }

    private String resolveKey(Recipient recipient) {
        if (recipient.getEmail()       != null) return recipient.getEmail();
        if (recipient.getPhone()       != null) return recipient.getPhone();
        if (recipient.getDeviceToken() != null) return recipient.getDeviceToken();
        return recipient.getName();
    }
}
