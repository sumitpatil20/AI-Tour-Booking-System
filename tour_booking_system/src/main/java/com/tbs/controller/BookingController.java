package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.BookingRequestDTO;
import com.tbs.dto.BookingResponseDTO;
import com.tbs.security.CustomUserDetails;
import com.tbs.service.BookingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class BookingController {

	private final BookingService bookingService;

	@PostMapping("/bookings")
	public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO dto,
			Authentication authentication) {

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		Long customerId = userDetails.getUser().getId();

		return new ResponseEntity<>(bookingService.createBooking(customerId, dto), HttpStatus.CREATED);
	}

	@GetMapping("/bookings")
	public ResponseEntity<List<BookingResponseDTO>> getMyBookings(Authentication authentication) {

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		Long customerId = userDetails.getUser().getId();

		return ResponseEntity.ok(bookingService.getCustomerBookings(customerId));
	}

	@GetMapping("/bookings/{bookingId}")
	public ResponseEntity<BookingResponseDTO> getBookingDetails(@PathVariable Long bookingId) {

		return ResponseEntity.ok(bookingService.getBookingDetails(bookingId));
	}

	@PutMapping("/bookings/{bookingId}/cancel")
	public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId) {

		return ResponseEntity.ok(bookingService.cancelBooking(bookingId));
	}
}