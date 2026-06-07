package com.tbs.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.PackageRequestDTO;
import com.tbs.dto.PackageResponseDTO;
import com.tbs.service.TourPackageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/planner/packages")
@RequiredArgsConstructor
public class TourPackageController {

	private final TourPackageService packageService;

	@PostMapping
	public ResponseEntity<PackageResponseDTO> createPackage(@Valid @RequestBody PackageRequestDTO dto,
			Principal principal) {

		return new ResponseEntity<>(packageService.createPackage(dto, principal.getName()), HttpStatus.CREATED);
	}

	@GetMapping("/{packageId}")
	public ResponseEntity<PackageResponseDTO> getPackageById(@PathVariable Long packageId) {

		return ResponseEntity.ok(packageService.getPackageById(packageId));
	}

	@GetMapping
	public ResponseEntity<List<PackageResponseDTO>> getAllPackages() {

		return ResponseEntity.ok(packageService.getAllPackages());
	}

	@GetMapping("/my-packages")
	public ResponseEntity<List<PackageResponseDTO>> getMyPackages(Principal principal) {

		return ResponseEntity.ok(packageService.getMyPackages(principal.getName()));
	}

	@PutMapping("/{packageId}")
	public ResponseEntity<PackageResponseDTO> updatePackage(@PathVariable Long packageId,
			@Valid @RequestBody PackageRequestDTO dto) {

		return ResponseEntity.ok(packageService.updatePackage(packageId, dto));
	}

	@DeleteMapping("/{packageId}")
	public ResponseEntity<String> deletePackage(@PathVariable Long packageId) {

		return ResponseEntity.ok(packageService.deletePackage(packageId));
	}
}