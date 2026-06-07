package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.DestinationRequestDTO;
import com.tbs.dto.DestinationResponseDTO;
import com.tbs.service.DestinationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/destinations")
@RequiredArgsConstructor
public class DestinationController {

	private final DestinationService destinationService;

	@PostMapping
	public ResponseEntity<DestinationResponseDTO> addDestination(@RequestBody @Valid DestinationRequestDTO dto) {

		return new ResponseEntity<>(destinationService.addDestination(dto), HttpStatus.CREATED);
	}

	@GetMapping("/{destinationId}")
	public ResponseEntity<DestinationResponseDTO> getDestinationById(@PathVariable Long destinationId) {

		return ResponseEntity.ok(destinationService.getDestinationById(destinationId));
	}

	@GetMapping
	public ResponseEntity<List<DestinationResponseDTO>> getAllDestinations() {

		return ResponseEntity.ok(destinationService.getAllDestinations());
	}

	@PutMapping("/{destinationId}")
	public ResponseEntity<DestinationResponseDTO> updateDestination(@PathVariable Long destinationId,
			@RequestBody @Valid DestinationRequestDTO dto) {

		return ResponseEntity.ok(destinationService.updateDestination(destinationId, dto));
	}

	@DeleteMapping("/{destinationId}")
	public ResponseEntity<String> deleteDestination(@PathVariable Long destinationId) {

		return ResponseEntity.ok(destinationService.deleteDestination(destinationId));
	}
}