package com.ecommerce.notification.template;

import java.util.Map;

/**
 * TEMPLATE METHOD PATTERN — Concrete Template
 * Builds a security / account alert notification.
 */
public class AccountAlertTemplate extends NotificationTemplate {

    @Override
    protected String buildSubject(Map<String, Object> data) {
        return "Security Alert: " + data.get("alertType");
    }

    @Override
    protected String buildBody(Map<String, Object> data) {
        return String.format(
            "Hello %s,%n%n" +
            "We detected a %s on your account.%n" +
            "Time: %s%n" +
            "Location: %s%n" +
            "If this was not you, please contact support immediately.",
            data.get("recipientName"),
            data.get("alertType"),
            data.get("timestamp"),
            data.get("location")
        );
    }
}
