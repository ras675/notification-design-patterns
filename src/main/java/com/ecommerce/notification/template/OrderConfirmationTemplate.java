package com.ecommerce.notification.template;

import java.util.List;
import java.util.Map;

/**
 * TEMPLATE METHOD PATTERN — Concrete Template
 * Builds an order confirmation notification.
 */
public class OrderConfirmationTemplate extends NotificationTemplate {

    @Override
    protected String buildSubject(Map<String, Object> data) {
        return "Order Confirmed: #" + data.get("orderId");
    }

    @SuppressWarnings("unchecked")
    @Override
    protected String buildBody(Map<String, Object> data) {
        List<String> items = (List<String>) data.get("items");
        double total = (double) data.get("total");

        return String.format(
            "Hello %s,%n%n" +
            "Your order #%s has been confirmed.%n" +
            "Items: %s%n" +
            "Total: $%.2f%n" +
            "Estimated delivery: %s",
            data.get("recipientName"),
            data.get("orderId"),
            String.join(", ", items),
            total,
            data.get("deliveryDate")
        );
    }
}
