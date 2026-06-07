package com.tbs.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.TourPackageResponseDTO;
import com.tbs.service.PackageBrowseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/packages")
public class PackageBrowseController {

	private final PackageBrowseService packageBrowseService;

	@GetMapping
	public ResponseEntity<List<TourPackageResponseDTO>> getAllPackages() {

		return ResponseEntity.ok(packageBrowseService.getAllPackages());
	}

	@GetMapping("/{packageId}")
	public ResponseEntity<TourPackageResponseDTO> getPackageDetails(@PathVariable Long packageId) {

		return ResponseEntity.ok(packageBrowseService.getPackageDetails(packageId));
	}

	@GetMapping("/destination/{destinationId}")
	public ResponseEntity<List<TourPackageResponseDTO>> getPackagesByDestination(@PathVariable Long destinationId) {

		return ResponseEntity.ok(packageBrowseService.getPackagesByDestination(destinationId));
	}

	@GetMapping("/search/price")
	public ResponseEntity<List<TourPackageResponseDTO>> searchByPrice(@RequestParam Double maxPrice) {

		return ResponseEntity.ok(packageBrowseService.searchByPrice(maxPrice));
	}

	@GetMapping("/search/duration")
	public ResponseEntity<List<TourPackageResponseDTO>> searchByDuration(@RequestParam Integer days) {

		return ResponseEntity.ok(packageBrowseService.searchByDuration(days));
	}

	@GetMapping("/search/name")
	public ResponseEntity<List<TourPackageResponseDTO>> searchByKeyword(@RequestParam String keyword) {

		return ResponseEntity.ok(packageBrowseService.searchByKeyword(keyword));
	}
}