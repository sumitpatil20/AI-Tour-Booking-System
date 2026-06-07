package com.tbs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tbs.dto.PlannerDashboardDTO;
import com.tbs.service.PlannerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/planner")
@RequiredArgsConstructor
public class PlannerController {

	private final PlannerService plannerService;

	@GetMapping("/dashboard")
	public ResponseEntity<PlannerDashboardDTO> getDashboard(Authentication authentication) {

		String email = authentication.getName();

		return ResponseEntity.ok(plannerService.getDashboard(email));
	}
}