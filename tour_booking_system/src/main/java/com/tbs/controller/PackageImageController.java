package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tbs.dto.PackageImageRequestDTO;
import com.tbs.dto.PackageImageResponseDTO;
import com.tbs.service.PackageImageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/planner")
@RequiredArgsConstructor
public class PackageImageController {

	private final PackageImageService imageService;

	@PostMapping("/packages/{packageId}/images")
	public ResponseEntity<PackageImageResponseDTO> addImage(@PathVariable Long packageId,
			@RequestBody @Valid PackageImageRequestDTO dto) {

		System.out.println(dto.getImageUrl());

		return new ResponseEntity<>(imageService.addImage(packageId, dto), HttpStatus.CREATED);
	}

	@GetMapping("/packages/{packageId}/images")
	public ResponseEntity<List<PackageImageResponseDTO>> getImages(@PathVariable Long packageId) {

		return ResponseEntity.ok(imageService.getImagesByPackage(packageId));
	}

	@DeleteMapping("/images/{imageId}")
	public ResponseEntity<String> deleteImage(@PathVariable Long imageId) {

		return ResponseEntity.ok(imageService.deleteImage(imageId));
	}
}