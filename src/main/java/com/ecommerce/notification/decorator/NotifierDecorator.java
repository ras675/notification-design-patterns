package com.ecommerce.notification.decorator;

import com.ecommerce.notification.model.Message;
import com.ecommerce.notification.model.Recipient;
import com.ecommerce.notification.model.SendResult;

/**
 * DECORATOR PATTERN — Abstract Decorator
 * Wraps any Notifier and delegates notify() to it.
 * Concrete decorators extend this and add behaviour around super.notify().
 */
public abstract class NotifierDecorator extends Notifier {

    private final Notifier wrapped;

    public NotifierDecorator(Notifier wrapped) {
        // Pass a dummy strategy — this decorator delegates entirely to wrapped
        super(null);
        this.wrapped = wrapped;
    }

    @Override
    public SendResult notify(Recipient recipient, Message message) {
        return wrapped.notify(recipient, message);
    }

    protected Notifier getWrapped() {
        return wrapped;
    }
}
