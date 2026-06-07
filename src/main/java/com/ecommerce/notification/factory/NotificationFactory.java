package com.ecommerce.notification.factory;

import com.ecommerce.notification.decorator.*;
import com.ecommerce.notification.strategy.*;
import com.ecommerce.notification.template.*;

/**
 * FACTORY PATTERN
 *
 * NotificationFactory.create() is the single wiring point.
 * It assembles:
 *   - the right NotificationStrategy  (from channel)
 *   - the right NotificationTemplate  (from type)
 *   - the right Decorator stack       (from options)
 *
 * Callers never reference concrete Strategy, Template, or Decorator classes.
 */
public class NotificationFactory {

    /**
     * @param type    "order_confirmation" | "account_alert" | "promotional"
     * @param channel "email" | "sms" | "push"
     * @param options decorator configuration
     * @return a fully wired NotificationBundle
     */
    public static NotificationBundle create(String type, String channel, NotificationOptions options) {

        // 1. Pick Strategy
        NotificationStrategy strategy = buildStrategy(channel);

        // 2. Pick Template
        NotificationTemplate template = buildTemplate(type);

        // 3. Wrap in base Notifier
        Notifier notifier = new Notifier(strategy);

        // 4. Layer decorators — order: RateLimit → Retry → Logging (outermost logs everything)
        if (options.isEnableRateLimit()) {
            notifier = new RateLimitDecorator(notifier, options.getRateLimit());
        }
        if (options.isEnableRetry()) {
            notifier = new RetryDecorator(notifier, options.getMaxRetries());
        }
        if (options.isEnableLogging()) {
            notifier = new LoggingDecorator(notifier);
        }

        return new NotificationBundle(notifier, template);
    }

    // Overload: no options → bare Notifier, no decorators
    public static NotificationBundle create(String type, String channel) {
        return create(type, channel, new NotificationOptions());
    }

    // ── Private helpers ──────────────────────────────────────

    private static NotificationStrategy buildStrategy(String channel) {
        return switch (channel) {
            case "email" -> new EmailStrategy();
            case "sms"   -> new SMSStrategy();
            case "push"  -> new PushNotificationStrategy();
            default      -> throw new IllegalArgumentException("Unknown channel: " + channel);
        };
    }

    private static NotificationTemplate buildTemplate(String type) {
        return switch (type) {
            case "order_confirmation" -> new OrderConfirmationTemplate();
            case "account_alert"      -> new AccountAlertTemplate();
            case "promotional"        -> new PromotionalTemplate();
            default -> throw new IllegalArgumentException("Unknown notification type: " + type);
        };
    }
}
