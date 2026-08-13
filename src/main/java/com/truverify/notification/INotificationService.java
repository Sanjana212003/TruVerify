package com.truverify.notification;

public interface INotificationService {
    void send(NotificationRequest request) throws Exception;
}
