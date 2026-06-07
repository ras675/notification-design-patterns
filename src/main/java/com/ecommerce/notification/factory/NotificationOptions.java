package com.ecommerce.notification.factory;

/**
 * Options passed to the Factory to control which Decorators are applied.
 */
public class NotificationOptions {

    private boolean enableLogging    = false;
    private boolean enableRetry      = false;
    private boolean enableRateLimit  = false;
    private int     maxRetries       = 3;
    private int     rateLimit        = 5;

    // Fluent builder methods
    public NotificationOptions withLogging()                { this.enableLogging   = true; return this; }
    public NotificationOptions withRetry(int maxRetries)    { this.enableRetry     = true; this.maxRetries = maxRetries; return this; }
    public NotificationOptions withRateLimit(int perMinute) { this.enableRateLimit = true; this.rateLimit  = perMinute; return this; }

    public boolean isEnableLogging()   { return enableLogging; }
    public boolean isEnableRetry()     { return enableRetry; }
    public boolean isEnableRateLimit() { return enableRateLimit; }
    public int     getMaxRetries()     { return maxRetries; }
    public int     getRateLimit()      { return rateLimit; }
}
