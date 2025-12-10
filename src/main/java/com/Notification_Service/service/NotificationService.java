package com.Notification_Service.service;

import com.Notification_Service.dto.NotificationRequest;
import com.Notification_Service.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {

    NotificationResponse createNotification(NotificationRequest request);
    NotificationResponse getNotification(Long id);
    List<NotificationResponse> getByRecipient(String recipient);
    List<NotificationResponse> getAll();
    NotificationResponse updateNotification(Long id, NotificationRequest request);
    void deleteNotification(Long id);
}
