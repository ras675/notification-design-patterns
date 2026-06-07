package com.ecommerce.notification.factory;

import com.ecommerce.notification.decorator.Notifier;
import com.ecommerce.notification.template.NotificationTemplate;

/**
 * Simple bundle returned by the Factory.
 * Holds the fully-decorated Notifier and the matching Template.
 */
public class NotificationBundle {

    private final Notifier notifier;
    private final NotificationTemplate template;

    public NotificationBundle(Notifier notifier, NotificationTemplate template) {
        this.notifier = notifier;
        this.template = template;
    }

    public Notifier getNotifier()           { return notifier; }
    public NotificationTemplate getTemplate() { return template; }
}
