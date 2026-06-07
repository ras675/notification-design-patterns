package com.ecommerce.notification.template;

import java.util.Map;

/**
 * TEMPLATE METHOD PATTERN — Concrete Template
 * Builds a promotional offer notification.
 */
public class PromotionalTemplate extends NotificationTemplate {

    @Override
    protected String buildSubject(Map<String, Object> data) {
        return "Exclusive Offer for You: " + data.get("offerTitle");
    }

    @Override
    protected String buildBody(Map<String, Object> data) {
        return String.format(
            "Hi %s,%n%n" +
            "%s%n%n" +
            "%s%n" +
            "Use code: %s | Valid until: %s",
            data.get("recipientName"),
            data.get("offerTitle"),
            data.get("description"),
            data.get("promoCode"),
            data.get("expiry")
        );
    }
}
