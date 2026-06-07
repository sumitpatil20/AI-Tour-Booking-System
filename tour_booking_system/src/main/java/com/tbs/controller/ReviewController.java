package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.ReviewRequestDTO;
import com.tbs.dto.ReviewResponseDTO;
import com.tbs.security.CustomUserDetails;
import com.tbs.service.ReviewService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ReviewController {

	private final ReviewService reviewService;

	@PostMapping("/customer/reviews")
	public ResponseEntity<ReviewResponseDTO> addReview(@RequestBody @Valid ReviewRequestDTO dto,
			Authentication authentication) {

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		Long customerId = userDetails.getUser().getId();

		return new ResponseEntity<>(reviewService.addReview(customerId, dto), HttpStatus.CREATED);
	}

	@GetMapping("/packages/{packageId}/reviews")
	public ResponseEntity<List<ReviewResponseDTO>> getReviews(@PathVariable Long packageId) {

		return ResponseEntity.ok(reviewService.getReviewsByPackage(packageId));
	}

	@DeleteMapping("/customer/reviews/{reviewId}")
	public ResponseEntity<String> deleteReview(@PathVariable Long reviewId) {

		return ResponseEntity.ok(reviewService.deleteReview(reviewId));
	}
}