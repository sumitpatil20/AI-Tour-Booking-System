package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.NotificationRequestDTO;
import com.tbs.dto.NotificationResponseDTO;
import com.tbs.entities.Notification;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.NotificationRepository;
import com.tbs.service.NotificationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

	private final NotificationRepository notificationRepo;

	private final ModelMapper mapper;

	@Override
	public NotificationResponseDTO createNotification(NotificationRequestDTO dto) {

		Notification notification = mapper.map(dto, Notification.class);

		Notification savedNotification = notificationRepo.save(notification);

		return mapper.map(savedNotification, NotificationResponseDTO.class);
	}

	@Override
	public List<NotificationResponseDTO> getAllNotifications() {

		return notificationRepo.findByIsActiveTrue().stream()
				.map(notification -> mapper.map(notification, NotificationResponseDTO.class)).toList();
	}

	@Override
	public String deleteNotification(Long notificationId) {

		Notification notification = notificationRepo.findByIdAndIsActiveTrue(notificationId)
				.orElseThrow(() -> new ResourceNotFoundException("Notification not found"));

		notification.setIsActive(false);

		notificationRepo.save(notification);

		return "Notification Deleted Successfully";
	}
}