package com.ecommerce.notification.model;

public class Recipient {
    private final String name;
    private final String email;
    private final String phone;
    private final String deviceToken;

    public Recipient(String name, String email, String phone, String deviceToken) {
        this.name        = name;
        this.email       = email;
        this.phone       = phone;
        this.deviceToken = deviceToken;
    }

    public String getName()        { return name; }
    public String getEmail()       { return email; }
    public String getPhone()       { return phone; }
    public String getDeviceToken() { return deviceToken; }
}
