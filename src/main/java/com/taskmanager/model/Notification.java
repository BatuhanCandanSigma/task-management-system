package com.taskmanager.model;

import java.time.LocalDateTime;

public class Notification {
    private final String id;
    private final String recipient;
    private final String message;
    private final NotificationType type;
    private final LocalDateTime createdAt;
    private boolean read;

    public Notification(String recipient, String message, NotificationType type) {
        this.id = java.util.UUID.randomUUID().toString();
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.createdAt = LocalDateTime.now();
        this.read = false;
    }

    public void markAsRead() {
        this.read = true;
    }

    public String getId() { return id; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public NotificationType getType() { return type; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public boolean isRead() { return read; }

    @Override
    public String toString() {
        String readStatus = read ? "[READ]" : "[UNREAD]";
        return String.format("%s [%s] %s: %s", readStatus, type, recipient, message);
    }
}
