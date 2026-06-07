package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.AdminDashboardDTO;
import com.tbs.dto.ContactMessageResponseDTO;
import com.tbs.dto.NotificationRequestDTO;
import com.tbs.dto.NotificationResponseDTO;
import com.tbs.service.AdminService;
import com.tbs.service.ContactMessageService;
import com.tbs.service.NotificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

	private final AdminService adminService;


	@GetMapping("/packages/pending")
	public ResponseEntity<?> getPendingPackages() {

		return ResponseEntity.ok(adminService.getPendingPackages());
	}

	@PutMapping("/packages/{packageId}/approve")
	public ResponseEntity<?> approvePackage(@PathVariable Long packageId) {

		return ResponseEntity.ok(adminService.approvePackage(packageId));
	}

	@PutMapping("/packages/{packageId}/reject")
	public ResponseEntity<?> rejectPackage(@PathVariable Long packageId) {

		return ResponseEntity.ok(adminService.rejectPackage(packageId));
	}

	@GetMapping("/dashboard")
	public ResponseEntity<AdminDashboardDTO> dashboard() {

		return ResponseEntity.ok(adminService.getDashboard());
	}

	private final ContactMessageService contactMessageService;

	@GetMapping("/contact-messages")
	public ResponseEntity<List<ContactMessageResponseDTO>> getAllMessages() {

		return ResponseEntity.ok(contactMessageService.getAllMessages());
	}

	@DeleteMapping("/contact-messages/{id}")
	public ResponseEntity<String> deleteMessage(@PathVariable Long id) {

		return ResponseEntity.ok(contactMessageService.deleteMessage(id));
	}


	private final NotificationService notificationService;

	@PostMapping("/notifications")
	public ResponseEntity<NotificationResponseDTO> createNotification(@RequestBody @Valid NotificationRequestDTO dto) {

		return new ResponseEntity<>(notificationService.createNotification(dto), HttpStatus.CREATED);
	}

	@GetMapping("/notifications")
	public ResponseEntity<List<NotificationResponseDTO>> getAllNotificationsForAdmin() {

		return ResponseEntity.ok(notificationService.getAllNotifications());
	}

	@DeleteMapping("/admin/notifications/{id}")
	public ResponseEntity<String> deleteNotification(@PathVariable Long id) {

		return ResponseEntity.ok(notificationService.deleteNotification(id));
	}

}