package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tbs.dto.PackageItineraryRequestDTO;
import com.tbs.dto.PackageItineraryResponseDTO;
import com.tbs.service.PackageItineraryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/planner")
@RequiredArgsConstructor
public class PackageItineraryController {

	private final PackageItineraryService itineraryService;

	@PostMapping("/packages/{packageId}/itinerary")
	public ResponseEntity<PackageItineraryResponseDTO> addItinerary(@PathVariable Long packageId,
			@RequestBody @Valid PackageItineraryRequestDTO dto) {

		return new ResponseEntity<>(itineraryService.addItinerary(packageId, dto), HttpStatus.CREATED);
	}

	@GetMapping("/packages/{packageId}/itinerary")
	public ResponseEntity<List<PackageItineraryResponseDTO>> getItinerary(@PathVariable Long packageId) {

		return ResponseEntity.ok(itineraryService.getItineraryByPackage(packageId));
	}

	@PutMapping("/itinerary/{itineraryId}")
	public ResponseEntity<PackageItineraryResponseDTO> updateItinerary(@PathVariable Long itineraryId,
			@RequestBody @Valid PackageItineraryRequestDTO dto) {

		return ResponseEntity.ok(itineraryService.updateItinerary(itineraryId, dto));
	}

	@DeleteMapping("/itinerary/{itineraryId}")
	public ResponseEntity<String> deleteItinerary(@PathVariable Long itineraryId) {

		return ResponseEntity.ok(itineraryService.deleteItinerary(itineraryId));
	}
}
