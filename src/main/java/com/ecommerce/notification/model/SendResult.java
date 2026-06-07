package com.ecommerce.notification.model;

public class SendResult {
    private final String channel;
    private final String status;
    private final String recipient;

    public SendResult(String channel, String status, String recipient) {
        this.channel   = channel;
        this.status    = status;
        this.recipient = recipient;
    }

    public String getChannel()   { return channel; }
    public String getStatus()    { return status; }
    public String getRecipient() { return recipient; }

    @Override
    public String toString() {
        return String.format("SendResult{channel='%s', status='%s', recipient='%s'}", channel, status, recipient);
    }
}
