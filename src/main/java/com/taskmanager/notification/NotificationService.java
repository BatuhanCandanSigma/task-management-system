package com.taskmanager.notification;

import com.taskmanager.model.Notification;
import com.taskmanager.model.NotificationType;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NotificationService {
    private final List<Notification> notifications;

    public NotificationService() {
        this.notifications = new ArrayList<>();
    }

    public void sendNotification(String recipient, String message, NotificationType type) {
        Notification notification = new Notification(recipient, message, type);
        notifications.add(notification);
    }

    public List<Notification> getNotificationsForUser(String username) {
        return notifications.stream()
                .filter(n -> n.getRecipient().equals(username))
                .collect(Collectors.toList());
    }

    public List<Notification> getUnreadNotificationsForUser(String username) {
        return notifications.stream()
                .filter(n -> n.getRecipient().equals(username) && !n.isRead())
                .collect(Collectors.toList());
    }

    public void markAllAsRead(String username) {
        notifications.stream()
                .filter(n -> n.getRecipient().equals(username))
                .forEach(Notification::markAsRead);
    }

    public int getUnreadCount(String username) {
        return (int) notifications.stream()
                .filter(n -> n.getRecipient().equals(username) && !n.isRead())
                .count();
    }

    public List<Notification> getAllNotifications() {
        return new ArrayList<>(notifications);
    }
}
