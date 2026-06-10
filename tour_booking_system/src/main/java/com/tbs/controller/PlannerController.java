package com.tbs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tbs.dto.BookingResponseDTO;
import com.tbs.dto.PlannerDashboardDTO;
import com.tbs.service.BookingService;
import com.tbs.service.PlannerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/planner")
@RequiredArgsConstructor
public class PlannerController {

	private final PlannerService plannerService;

	private final BookingService bookingService;
	
	@GetMapping("/dashboard")
	public ResponseEntity<PlannerDashboardDTO> getDashboard(Authentication authentication) {

		String email = authentication.getName();

		return ResponseEntity.ok(plannerService.getDashboard(email));
	}

	@GetMapping("/bookings")
	public ResponseEntity<List<BookingResponseDTO>>
	getMyBookings(Authentication authentication) {

	    return ResponseEntity.ok(
	            plannerService.getMyBookings(
	                    authentication.getName()));
	}
}