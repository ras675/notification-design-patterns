package com.ecommerce.notification;

import com.ecommerce.notification.factory.NotificationBundle;
import com.ecommerce.notification.factory.NotificationFactory;
import com.ecommerce.notification.factory.NotificationOptions;
import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Demo Runner — exercises all four design patterns end-to-end.
 *
 * Patterns demonstrated:
 *   Strategy       → EmailStrategy, SMSStrategy, PushNotificationStrategy
 *   Template Method → OrderConfirmationTemplate, AccountAlertTemplate, PromotionalTemplate
 *   Decorator      → LoggingDecorator, RetryDecorator, RateLimitDecorator
 *   Factory        → NotificationFactory
 */
public class Main {

    public static void main(String[] args) {

        Recipient alice = new Recipient("Alice", "alice@example.com", "+1555001001", "tok_alice_abc");
        Recipient bob   = new Recipient("Bob",   "bob@example.com",   "+1555002002", "tok_bob_xyz");

        // ── Demo 1: Order Confirmation via Email (Logging + Retry) ──
        divider("DEMO 1 — Order Confirmation via Email");

        NotificationBundle bundle1 = NotificationFactory.create(
            "order_confirmation", "email",
            new NotificationOptions().withLogging().withRetry(3)
        );

        Map<String, Object> orderData = new HashMap<>();
        orderData.put("recipientName", alice.getName());
        orderData.put("orderId",       "ORD-78432");
        orderData.put("items",         Arrays.asList("Wireless Keyboard", "USB-C Hub"));
        orderData.put("total",         149.98);
        orderData.put("deliveryDate",  "June 12, 2026");

        Message orderMsg = bundle1.getTemplate().build(orderData);
        bundle1.getNotifier().notify(alice, orderMsg);

        // ── Demo 2: Security Alert via SMS (Logging + Rate Limit = 2) ──
        divider("DEMO 2 — Security Alert via SMS (rate limit = 2)");

        NotificationBundle bundle2 = NotificationFactory.create(
            "account_alert", "sms",
            new NotificationOptions().withLogging().withRateLimit(2)
        );

        Map<String, Object> alertData = new HashMap<>();
        alertData.put("recipientName", bob.getName());
        alertData.put("alertType",     "suspicious login");
        alertData.put("timestamp",     "2026-06-07 14:32:00 UTC");
        alertData.put("location",      "Dhaka, BD");

        // 3rd call should be rate-limited
        for (int i = 0; i < 3; i++) {
            Message alertMsg = bundle2.getTemplate().build(alertData);
            bundle2.getNotifier().notify(bob, alertMsg);
        }

        // ── Demo 3: Promotional via Push Notification (Logging only) ──
        divider("DEMO 3 — Promotional via Push Notification");

        NotificationBundle bundle3 = NotificationFactory.create(
            "promotional", "push",
            new NotificationOptions().withLogging()
        );

        Map<String, Object> promoData = new HashMap<>();
        promoData.put("recipientName", alice.getName());
        promoData.put("offerTitle",    "Summer Sale — 40% Off Electronics");
        promoData.put("description",   "Shop the biggest deals of the season. Limited stock available.");
        promoData.put("promoCode",     "SUMMER40");
        promoData.put("expiry",        "June 30, 2026");

        Message promoMsg = bundle3.getTemplate().build(promoData);
        bundle3.getNotifier().notify(alice, promoMsg);

        // ── Demo 4: Same Alert Type — Different Channel (Email) ──
        divider("DEMO 4 — Same Alert Type, Different Channel (Email)");

        NotificationBundle bundle4 = NotificationFactory.create(
            "account_alert", "email",
            new NotificationOptions().withLogging()
        );

        Map<String, Object> alertData2 = new HashMap<>();
        alertData2.put("recipientName", alice.getName());
        alertData2.put("alertType",     "password changed");
        alertData2.put("timestamp",     "2026-06-07 09:15:00 UTC");
        alertData2.put("location",      "Gazipur, BD");

        Message alertMsg2 = bundle4.getTemplate().build(alertData2);
        bundle4.getNotifier().notify(alice, alertMsg2);

        System.out.println("\n✅  All demos complete.\n");
    }

    private static void divider(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }
}
