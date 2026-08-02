package com.drivefix.service;

import com.drivefix.dto.NotificationDTO;
import com.drivefix.dto.NotificationRequestDTO;

import java.util.List;

public interface NotificationService {
    void createNotification(NotificationRequestDTO dto);
    List<NotificationDTO> getUserNotifications(Long userId);
    void markAsRead(Long notificationId);
    void deleteNotification(Long notificationId);
    long getUnreadCount(Long userId);
}
