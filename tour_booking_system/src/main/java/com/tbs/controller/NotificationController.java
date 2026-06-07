package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.NotificationRequestDTO;
import com.tbs.dto.NotificationResponseDTO;
import com.tbs.service.NotificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class NotificationController {

	private final NotificationService notificationService;

	/*
	 * Customer APIs
	 */

	@GetMapping("/customer/notifications")
	public ResponseEntity<List<NotificationResponseDTO>> getAllNotificationsForCustomer() {

		return ResponseEntity.ok(notificationService.getAllNotifications());
	}
}