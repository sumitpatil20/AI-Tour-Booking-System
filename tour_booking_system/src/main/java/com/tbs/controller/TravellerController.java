package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.TravellerRequestDTO;
import com.tbs.dto.TravellerResponseDTO;
import com.tbs.service.TravellerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class TravellerController {

	private final TravellerService travellerService;

	@PostMapping("/bookings/{bookingId}/travellers")
	public ResponseEntity<TravellerResponseDTO> addTraveller(@PathVariable Long bookingId,
			@RequestBody @Valid TravellerRequestDTO dto) {

		return new ResponseEntity<>(travellerService.addTraveller(bookingId, dto), HttpStatus.CREATED);
	}

	@GetMapping("/bookings/{bookingId}/travellers")
	public ResponseEntity<List<TravellerResponseDTO>> getTravellers(@PathVariable Long bookingId) {

		return ResponseEntity.ok(travellerService.getTravellersByBooking(bookingId));
	}

	@PutMapping("/travellers/{travellerId}")
	public ResponseEntity<TravellerResponseDTO> updateTraveller(@PathVariable Long travellerId,
			@RequestBody @Valid TravellerRequestDTO dto) {

		return ResponseEntity.ok(travellerService.updateTraveller(travellerId, dto));
	}

	@DeleteMapping("/travellers/{travellerId}")
	public ResponseEntity<String> deleteTraveller(@PathVariable Long travellerId) {

		return ResponseEntity.ok(travellerService.deleteTraveller(travellerId));
	}
}