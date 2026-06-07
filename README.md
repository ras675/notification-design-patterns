# Notification System — Design Patterns Demo

A Java implementation demonstrating **Strategy**, **Decorator**, **Factory**, and **Template Method** patterns in a single cohesive scenario: an e-commerce notification system.

## Project Structure

```
src/main/java/com/ecommerce/notification/
├── Main.java                          ← Demo runner (4 end-to-end scenarios)
├── model/
│   ├── Recipient.java
│   ├── Message.java
│   └── SendResult.java
├── strategy/                          ← STRATEGY PATTERN
│   ├── NotificationStrategy.java      (interface)
│   ├── EmailStrategy.java
│   ├── SMSStrategy.java
│   └── PushNotificationStrategy.java
├── template/                          ← TEMPLATE METHOD PATTERN
│   ├── NotificationTemplate.java      (abstract base)
│   ├── OrderConfirmationTemplate.java
│   ├── AccountAlertTemplate.java
│   └── PromotionalTemplate.java
├── decorator/                         ← DECORATOR PATTERN
│   ├── Notifier.java                  (base component)
│   ├── NotifierDecorator.java         (abstract decorator)
│   ├── LoggingDecorator.java
│   ├── RetryDecorator.java
│   └── RateLimitDecorator.java
└── factory/                           ← FACTORY PATTERN
    ├── NotificationFactory.java
    ├── NotificationBundle.java
    └── NotificationOptions.java
```

## Requirements

- Java 17+
- Maven 3.6+

## How to Run

```bash
# Compile
mvn compile

# Run
mvn exec:java -Dexec.mainClass="com.ecommerce.notification.Main"

# Or: build a JAR and run it
mvn package
java -jar target/notification-system-1.0.0.jar
```

## GitHub

https://github.com/ras675/notification-design-patterns
