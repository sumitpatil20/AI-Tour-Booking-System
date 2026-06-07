package com.tbs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.WishlistResponseDTO;
import com.tbs.security.CustomUserDetails;
import com.tbs.service.WishlistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class WishlistController {

	private final WishlistService wishlistService;

	@PostMapping("/wishlist/{packageId}")
	public ResponseEntity<WishlistResponseDTO> addToWishlist(@PathVariable Long packageId,
			Authentication authentication) {

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		Long customerId = userDetails.getUser().getId();

		return new ResponseEntity<>(wishlistService.addToWishlist(customerId, packageId), HttpStatus.CREATED);
	}

	@GetMapping("/wishlist")
	public ResponseEntity<List<WishlistResponseDTO>> getWishlist(Authentication authentication) {

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		Long customerId = userDetails.getUser().getId();

		return ResponseEntity.ok(wishlistService.getWishlist(customerId));
	}

	@DeleteMapping("/wishlist/{wishlistId}")
	public ResponseEntity<String> removeWishlist(@PathVariable Long wishlistId) {

		return ResponseEntity.ok(wishlistService.removeFromWishlist(wishlistId));
	}
}