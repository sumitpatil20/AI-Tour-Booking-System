package com.tbs.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tbs.dto.AIRequestDTO;
import com.tbs.dto.AIResponseDTO;
import com.tbs.service.AIQueryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customer/ai")
@RequiredArgsConstructor
public class AIQueryController {

	private final AIQueryService aiQueryService;

	@PostMapping("/trip-plan")
	public ResponseEntity<AIResponseDTO> generatePlan(@RequestBody AIRequestDTO dto, Principal principal) {

		return ResponseEntity.ok(aiQueryService.generateTripPlan(principal.getName(), dto));
	}
}
