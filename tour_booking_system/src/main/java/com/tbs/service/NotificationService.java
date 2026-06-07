package com.tbs.service;

import java.util.List;

import com.tbs.dto.NotificationRequestDTO;
import com.tbs.dto.NotificationResponseDTO;

public interface NotificationService {
	NotificationResponseDTO createNotification(NotificationRequestDTO dto);

	List<NotificationResponseDTO> getAllNotifications();

	String deleteNotification(Long notificationId);
}
