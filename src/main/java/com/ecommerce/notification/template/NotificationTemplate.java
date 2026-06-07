package com.ecommerce.notification.template;

import com.ecommerce.notification.model.Message;
import java.util.Map;

/**
 * TEMPLATE METHOD PATTERN — Abstract Base Class
 *
 * build() is the template method. It defines the fixed algorithm skeleton:
 *   1. validate(data)
 *   2. buildSubject(data)
 *   3. buildBody(data)
 *   4. buildFooter()   ← same for all subclasses
 *
 * Subclasses override buildSubject() and buildBody() only.
 */
public abstract class NotificationTemplate {

    // Template method — final so subclasses cannot change the skeleton
    public final Message build(Map<String, Object> data) {
        validate(data);
        String subject = buildSubject(data);
        String body    = buildBody(data) + "\n\n" + buildFooter();
        return new Message(subject, body);
    }

    // Common step — identical for every notification type
    protected void validate(Map<String, Object> data) {
        if (data == null || !data.containsKey("recipientName")) {
            throw new IllegalArgumentException("recipientName is required in data map");
        }
    }

    // Common footer — identical for every notification type
    protected String buildFooter() {
        return "--- This is an automated notification. Please do not reply. ---";
    }

    // Abstract steps — each subclass MUST provide its own implementation
    protected abstract String buildSubject(Map<String, Object> data);
    protected abstract String buildBody(Map<String, Object> data);
}
