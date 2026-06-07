package com.tbs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.DestinationResponseDTO;
import com.tbs.service.DestinationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/destinations")
public class PublicDestinationController {

	private final DestinationService destinationService;

	@GetMapping
	public ResponseEntity<List<DestinationResponseDTO>> getAllDestinations() {

		return ResponseEntity.ok(destinationService.getAllDestinations());
	}

	@GetMapping("/{id}")
	public ResponseEntity<DestinationResponseDTO> getDestinationById(@PathVariable Long id) {

		return ResponseEntity.ok(destinationService.getDestinationById(id));
	}
}